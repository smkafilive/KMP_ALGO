import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the Text: ");
        String text = sc.nextLine();

        System.out.print("Enter the Pattern: ");
        String pattern = sc.nextLine();

        KMP kmp = new KMP();
        kmp.search(text, pattern);

        sc.close();
    }
}
