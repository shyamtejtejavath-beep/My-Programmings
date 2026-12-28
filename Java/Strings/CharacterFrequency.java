import java.util.Scanner;

public class CharacterFrequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        int[] frequency = new int[256];

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch < 256) {
                frequency[ch]++;
            }
        }

        System.out.println("Character frequencies:");

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch < 256 && frequency[ch] > 0) {
                System.out.println(ch + " = " + frequency[ch]);
                frequency[ch] = 0;
            }
        }

        sc.close();
    }
}
