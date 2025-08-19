package com.byted.cast.linkcommon.cybergarage.util;

/* loaded from: classes41.dex */
public final class StringUtil {
    public static final boolean hasData(String str) {
        if (str == null || str.length() <= 0) {
            return false;
        }
        return true;
    }

    public static final int toInteger(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            Debug.warning(e);
            return 0;
        }
    }

    public static final long toLong(String str) {
        try {
            return Long.parseLong(str);
        } catch (Exception e) {
            Debug.warning(e);
            return 0L;
        }
    }

    public static final int findFirstNotOf(String str, String str2) {
        return findOf(str, str2, 0, str.length() - 1, 1, false);
    }

    public static final int findFirstOf(String str, String str2) {
        return findOf(str, str2, 0, str.length() - 1, 1, true);
    }

    public static final int findLastNotOf(String str, String str2) {
        return findOf(str, str2, str.length() - 1, 0, -1, false);
    }

    public static final int findLastOf(String str, String str2) {
        return findOf(str, str2, str.length() - 1, 0, -1, true);
    }

    public static final String trim(String str, String str2) {
        int iFindFirstNotOf = findFirstNotOf(str, str2);
        if (iFindFirstNotOf < 0) {
            return str;
        }
        String strSubstring = str.substring(iFindFirstNotOf, str.length());
        int iFindLastNotOf = findLastNotOf(strSubstring, str2);
        if (iFindLastNotOf < 0) {
            return strSubstring;
        }
        return strSubstring.substring(0, iFindLastNotOf + 1);
    }

    public static final int findOf(String str, String str2, int i, int i2, int i3, boolean z) {
        if (i3 == 0) {
            return -1;
        }
        int length = str2.length();
        while (true) {
            if (i3 > 0) {
                if (i2 < i) {
                    return -1;
                }
            } else if (i < i2) {
                return -1;
            }
            char cCharAt = str.charAt(i);
            int i4 = 0;
            for (int i5 = 0; i5 < length; i5++) {
                char cCharAt2 = str2.charAt(i5);
                if (z) {
                    if (cCharAt == cCharAt2) {
                        return i;
                    }
                } else {
                    if (cCharAt != cCharAt2) {
                        i4++;
                    }
                    if (i4 == length) {
                        return i;
                    }
                }
            }
            i += i3;
        }
    }
}
