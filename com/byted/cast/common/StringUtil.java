package com.byted.cast.common;

import android.text.TextUtils;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Matcher;

/* loaded from: classes3.dex */
public final class StringUtil {
    public static String zhPattern = "[一-龥。；，：“”（）、？《》\\s+]+";

    public static String getNonEmptyString(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return str;
    }

    public static boolean hasData(String str) {
        if (str == null || str.length() <= 0) {
            return false;
        }
        return true;
    }

    public static boolean isEmpty(String str) {
        if (str != null && str.length() != 0) {
            return false;
        }
        return true;
    }

    public static int toInteger(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            Logger.e(e.getMessage());
            return 0;
        }
    }

    public static long toLong(String str) {
        try {
            return Long.parseLong(str);
        } catch (Exception e) {
            Logger.e(e.getMessage());
            return 0L;
        }
    }

    public static String base64(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return Base64.encodeToString(str.getBytes(), 2);
        } catch (AssertionError unused) {
            return null;
        }
    }

    public static String filterSpecChinese(String str) {
        try {
            return encode(str, "UTF-8");
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("UnsupportedEncoding:");
            sb.append(e);
            Logger.w("StringUtil", StringBuilderCache.release(sb));
            return str;
        }
    }

    public static boolean isNumeric(String str) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("-?[0-9]*").matcher(str).matches();
        } catch (Exception e) {
            Logger.e(e.getMessage());
            return false;
        }
    }

    public static String transMapToString(Map map) {
        String string;
        String str;
        StringBuffer stringBuffer = new StringBuffer("{");
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String string2 = entry.getKey().toString();
            if (entry.getValue() == null) {
                string = "";
            } else {
                string = entry.getValue().toString();
            }
            if (TextUtils.equals("ip", string2)) {
                if (!TextUtils.equals("overseasPlug", "internal") && !TextUtils.equals("overseas", "internal")) {
                    string = base64(string);
                } else {
                    string = "xxx.xxx.xxx.xxx";
                }
            }
            stringBuffer.append(string2);
            stringBuffer.append(com.xiaomi.mipush.sdk.Constants.COLON_SEPARATOR);
            stringBuffer.append(string);
            if (it.hasNext()) {
                str = ";";
            } else {
                str = "}";
            }
            stringBuffer.append(str);
        }
        return stringBuffer.toString();
    }

    public static int findFirstNotOf(String str, String str2) {
        return findOf(str, str2, 0, str.length() - 1, 1, false);
    }

    public static int findFirstOf(String str, String str2) {
        return findOf(str, str2, 0, str.length() - 1, 1, true);
    }

    public static int findLastNotOf(String str, String str2) {
        return findOf(str, str2, str.length() - 1, 0, -1, false);
    }

    public static int findLastOf(String str, String str2) {
        return findOf(str, str2, str.length() - 1, 0, -1, true);
    }

    public static String trim(String str, String str2) {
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

    public static String encode(String str, String str2) {
        Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(zhPattern).matcher(str);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            matcher.appendReplacement(stringBuffer, URLEncoder.encode(matcher.group(0), str2));
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    public static int findOf(String str, String str2, int i, int i2, int i3, boolean z) {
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
