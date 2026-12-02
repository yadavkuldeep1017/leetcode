class Solution {
    public long countValidSubstrings(String s) {
        long ans = 0;
        int n = s.length();
        int start = 0;
        char[] ch = s.toCharArray();
        for(int i = 0; i < n; i++){
            if(i > 1 && s.substring(i - 2, i + 1).equals("abc")){
                start = i - 1;
                ans += 2;
            }
            else{
                ans += (i - start) + 1;
            }
        }
        return ans;
    }
}