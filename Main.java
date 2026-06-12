import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str = sc.next();
        HashMap<Integer, Integer> firstPos = new HashMap<>();

        int balance = 0;
        int longest = 0;

        firstPos.put(0, -1);

        for (int i = 0; i < str.length(); i++) {

            if (str.charAt(i) == '1') {
                balance++;
            } else {
                balance--;
            }

            if (firstPos.containsKey(balance)) {
                int len = i - firstPos.get(balance);
                longest = Math.max(longest, len);
            } else {
                firstPos.put(balance, i);
            }
        }

        System.out.print(longest);
    }
}
