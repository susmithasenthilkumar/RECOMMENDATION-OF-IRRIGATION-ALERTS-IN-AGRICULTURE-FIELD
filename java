import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;
public class SmartIrrigationModule extends JFrame implements ActionListener {
private JLabel moistureLabel, pumpStatusLabel, alertLabel, recommendationLabel,
appAlertLabel;
private JButton startButton, stopButton;
private Timer sensorTimer;
private boolean pumpOn = false;
private Random random = new Random();
public SmartIrrigationModule() {
setTitle(" Smart Irrigation Module - Real-Time IoT Monitoring");
setSize(700, 500);
setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
setLocationRelativeTo(null);
setLayout(new BorderLayout(20, 20));
getContentPane().setBackground(new Color(230, 244, 235));
JLabel header = new JLabel(" SMART IRRIGATION & ALERT SYSTEM",
SwingConstants.CENTER);
header.setFont(new Font("Georgia", Font.BOLD, 22));
header.setForeground(new Color(0, 100, 0));
add(header, BorderLayout.NORTH);
JPanel mainPanel = new JPanel(new GridLayout(5, 1, 15, 15));
mainPanel.setBackground(new Color(230, 244, 235));
mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
moistureLabel = new JLabel("Soil Moisture: --", SwingConstants.CENTER);
moistureLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
mainPanel.add(moistureLabel);
pumpStatusLabel = new JLabel("Pump Status: OFF", SwingConstants.CENTER);
pumpStatusLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
pumpStatusLabel.setForeground(Color.RED);
mainPanel.add(pumpStatusLabel);
alertLabel = new JLabel("System Idle. Click Start.", SwingConstants.CENTER);
alertLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
alertLabel.setForeground(new Color(70, 70, 70));
mainPanel.add(alertLabel);
recommendationLabel = new JLabel("Recommendation: --", SwingConstants.CENTER);
recommendationLabel.setFont(new Font("Segoe UI", Font.ITALIC, 15));
recommendationLabel.setForeground(new Color(0, 90, 140));
mainPanel.add(recommendationLabel);
appAlertLabel = new JLabel(" Mobile App Alert: --", SwingConstants.CENTER);
appAlertLabel.setFont(new Font("Segoe UI", Font.BOLD, 15));
appAlertLabel.setForeground(new Color(150, 50, 0));
mainPanel.add(appAlertLabel);
add(mainPanel, BorderLayout.CENTER);
JPanel btnPanel = new JPanel(new FlowLayout());
btnPanel.setBackground(new Color(230, 244, 235));
startButton = createButton("Start Monitoring");
stopButton = createButton("Stop Monitoring");
btnPanel.add(startButton);
btnPanel.add(stopButton);
add(btnPanel, BorderLayout.SOUTH);
sensorTimer = new Timer(3000, e -> simulateSensor());
setVisible(true);
}
private JButton createButton(String text) {
JButton btn = new JButton(text);
btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
btn.setBackground(new Color(70, 160, 80));
btn.setForeground(Color.WHITE);
btn.setFocusPainted(false);
btn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
btn.addActionListener(this);
return btn;
}
private void simulateSensor() {
// Generate moisture data
int moisture = random.nextInt(1024);
moistureLabel.setText("Soil Moisture: " + moisture);
// Smart Pump Logic
if (moisture > 800) {
pumpOn = true;
pumpStatusLabel.setText("Pump Status: ON");
pumpStatusLabel.setForeground(new Color(0, 130, 0));
alertLabel.setText("⚠ Soil Dry – Irrigation Required!");
recommendationLabel.setText("Recommendation: Start watering immediately.");
sendMobileAlert("Soil is dry. Pump activated automatically.");
}
else if (moisture < 400) {
pumpOn = false;
pumpStatusLabel.setText("Pump Status: OFF");
pumpStatusLabel.setForeground(Color.RED);
alertLabel.setText(" Soil Wet – Irrigation Not Required.");
recommendationLabel.setText("Recommendation: Do NOT irrigate now.");
sendMobileAlert("Soil has enough water. Pump turned OFF.");
}
else {
alertLabel.setText(" Soil Moisture Normal.");
recommendationLabel.setText("Recommendation: Check again later.");
pumpStatusLabel.setForeground(Color.ORANGE);
pumpStatusLabel.setText("Pump Status: STANDBY");
}
}
private void sendMobileAlert(String message) {
appAlertLabel.setText(" Mobile App Alert: " + message);
System.out.println(" SENDING TO MOBILE APP: " + message);
}
@Override
public void actionPerformed(ActionEvent e) {
if (e.getSource() == startButton) {
sensorTimer.start();
alertLabel.setText(" Monitoring Started...");
}
else if (e.getSource() == stopButton) {
sensorTimer.stop();
alertLabel.setText("⏹ Monitoring Stopped.");
recommendationLabel.setText("Recommendation: --");
appAlertLabel.setText(" Mobile App Alert: --");
}
}
public static void main(String[] args) {
SwingUtilities.invokeLater(SmartIrrigationModule::new);
}
}
