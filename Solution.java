
class Solution {
    public int longestValidParentheses(String s) {
        int n = s.length();
        int[] dp = new int[n];
        int maxLength = 0;

        for (int i = 1; i < n; i++) {
            if (s.charAt(i) == ')') {

                if (s.charAt(i - 1) == '(') {
                    dp[i] = 2;

                    if (i >= 2) {
                        dp[i] += dp[i - 2];
                    }
                } else {
                    int previousLength = dp[i - 1];
                    int openIndex = i - previousLength - 1;

                    if (openIndex >= 0 &&
                        s.charAt(openIndex) == '(') {

                        dp[i] = previousLength + 2;

                        if (openIndex > 0) {
                            dp[i] += dp[openIndex - 1];
                        }
                    }
                }

                maxLength = Math.max(maxLength, dp[i]);
            }
        }

        return maxLength;
    }
}
