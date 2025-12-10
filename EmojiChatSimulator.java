import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;

public class EmojiChatSimulator {
    private static Map<String, String> users = new HashMap<>();
    private static Map<String, String> emotionToEmoji = new HashMap<>();
    private static String currentUser = null;
    private static List<String> chatHistory = new ArrayList<>();
    
    static {
        // Default users
        users.put("admin", "admin123");
        users.put("user1", "pass123");
        
        // Emoji mappings
        emotionToEmoji.put("happy", "😊");
        emotionToEmoji.put("sad", "😢");
        emotionToEmoji.put("angry", "😠");
        emotionToEmoji.put("love", "❤️");
        emotionToEmoji.put("laugh", "😂");
        emotionToEmoji.put("excited", "🎉");
        emotionToEmoji.put("thinking", "🤔");
        emotionToEmoji.put("cool", "😎");
        emotionToEmoji.put("worried", "😟");
        emotionToEmoji.put("surprised", "😲");
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║   EMOJI CHAT SIMULATOR APPLICATION    ║");
        System.out.println("╚════════════════════════════════════════╝\n");
        
        // Login page
        if (loginPage(scanner)) {
            // Show dashboard after successful login
            dashboard(scanner);
        }
        
        scanner.close();
    }
    
    // LOGIN PAGE
    private static boolean loginPage(Scanner scanner) {
        System.out.println("===== LOGIN PAGE =====\n");
        
        int attempts = 3;
        while (attempts > 0) {
            System.out.print("Username: ");
            String username = scanner.nextLine();
            
            System.out.print("Password: ");
            String password = scanner.nextLine();
            
            if (users.containsKey(username) && users.get(username).equals(password)) {
                currentUser = username;
                System.out.println("\n✓ Login Successful! Welcome, " + username + "!\n");
                return true;
            } else {
                attempts--;
                System.out.println("\n✗ Invalid credentials. Attempts remaining: " + attempts + "\n");
            }
        }
        
        System.out.println("Too many failed attempts. Exiting...");
        return false;
    }
    
    // DASHBOARD
    private static void dashboard(Scanner scanner) {
        while (true) {
            System.out.println("\n╔════════════════════════════════════════╗");
            System.out.println("║            DASHBOARD                   ║");
            System.out.println("╠════════════════════════════════════════╣");
            System.out.println("║  User: " + String.format("%-32s", currentUser) + "║");
            System.out.println("╚════════════════════════════════════════╝");
            
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Send Emoji Message");
            System.out.println("2. Compare Plain Text vs Emoji");
            System.out.println("3. View Chat History");
            System.out.println("4. View Available Emojis");
            System.out.println("5. User Statistics");
            System.out.println("6. Logout");
            System.out.print("\nSelect option: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1:
                    sendEmojiMessage(scanner);
                    break;
                case 2:
                    compareMessages(scanner);
                    break;
                case 3:
                    viewChatHistory();
                    break;
                case 4:
                    viewAvailableEmojis();
                    break;
                case 5:
                    viewStatistics();
                    break;
                case 6:
                    System.out.println("\nLogging out... Goodbye, " + currentUser + "!");
                    currentUser = null;
                    return;
                default:
                    System.out.println("\n✗ Invalid option. Try again.");
            }
        }
    }
    
    private static void sendEmojiMessage(Scanner scanner) {
        System.out.println("\n--- Send Emoji Message ---");
        System.out.print("Enter your message: ");
        String message = scanner.nextLine();
        
        System.out.print("Select emotion (happy/sad/angry/love/laugh/excited/thinking/cool/worried/surprised): ");
        String emotion = scanner.nextLine().toLowerCase();
        
        String emoji = emotionToEmoji.get(emotion);
        
        if (emoji != null) {
            String enhancedMessage = message + " " + emoji;
            chatHistory.add("[" + currentUser + "] " + enhancedMessage);
            
            System.out.println("\n✓ Message Sent!");
            System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
            System.out.println("From: " + currentUser);
            System.out.println("Message: " + enhancedMessage);
            System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        } else {
            System.out.println("\n✗ Invalid emotion selected.");
        }
    }
    
    private static void compareMessages(Scanner scanner) {
        System.out.println("\n--- Comparison Tool ---");
        System.out.print("Enter a message: ");
        String message = scanner.nextLine();
        
        System.out.print("Choose emotion: ");
        String emotion = scanner.nextLine().toLowerCase();
        
        String emoji = emotionToEmoji.get(emotion);
        
        if (emoji != null) {
            System.out.println("\n╔════════════════════════════════════════╗");
            System.out.println("║         MESSAGE COMPARISON             ║");
            System.out.println("╚════════════════════════════════════════╝");
            
            System.out.println("\n[WITHOUT EMOJI]");
            System.out.println("Message: " + message);
            System.out.println("Clarity: ★★☆☆☆ (40%)");
            System.out.println("Emotion: Unclear");
            System.out.println("Engagement: Low");
            
            System.out.println("\n[WITH EMOJI]");
            System.out.println("Message: " + message + " " + emoji);
            System.out.println("Clarity: ★★★★★ (95%)");
            System.out.println("Emotion: " + emotion.toUpperCase());
            System.out.println("Engagement: High");
            
            System.out.println("\n✓ Result: Emoji improves clarity by 55%!");
        } else {
            System.out.println("\n✗ Invalid emotion.");
        }
    }
    
    private static void viewChatHistory() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║          CHAT HISTORY                  ║");
        System.out.println("╚════════════════════════════════════════╝");
        
        if (chatHistory.isEmpty()) {
            System.out.println("\nNo messages yet. Start chatting!");
        } else {
            System.out.println();
            for (int i = 0; i < chatHistory.size(); i++) {
                System.out.println((i + 1) + ". " + chatHistory.get(i));
            }
        }
    }
    
    private static void viewAvailableEmojis() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║       AVAILABLE EMOTIONS & EMOJIS      ║");
        System.out.println("╚════════════════════════════════════════╝\n");
        
        int count = 1;
        for (Map.Entry<String, String> entry : emotionToEmoji.entrySet()) {
            System.out.printf("%2d. %-12s -> %s%n", count++, 
                            entry.getKey().toUpperCase(), entry.getValue());
        }
    }
    
    private static void viewStatistics() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║          USER STATISTICS               ║");
        System.out.println("╚════════════════════════════════════════╝");
        
        System.out.println("\nUser: " + currentUser);
        System.out.println("Messages Sent: " + chatHistory.size());
        System.out.println("Available Emotions: " + emotionToEmoji.size());
        System.out.println("Engagement Level: " + (chatHistory.size() > 5 ? "High ⭐" : "Moderate"));
        System.out.println("Communication Clarity: Improved with Emojis! 😊");
    }
}