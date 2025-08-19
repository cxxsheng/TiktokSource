package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: X.119x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194978119x {
    public static volatile Pattern LIZ;

    public static boolean LJI(char c) {
        return c >= 19968 && c <= 40869;
    }

    public static Pattern LIZJ() {
        if (LIZ == null) {
            synchronized (C194978119x.class) {
                if (LIZ == null) {
                    LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(?:[\\uD83C\\uDF00-\\uD83D\\uDDFF]|[\\uD83E\\uDD00-\\uD83E\\uDDFF]|[\\uD83D\\uDE00-\\uD83D\\uDE4F]|[\\uD83D\\uDE80-\\uD83D\\uDEFF]|[\\u2600-\\u26FF]\\uFE0F?|[\\u2700-\\u27BF]\\uFE0F?|\\u24C2\\uFE0F?|[\\uD83C\\uDDE6-\\uD83C\\uDDFF]{1,2}|[\\uD83C\\uDD70\\uD83C\\uDD71\\uD83C\\uDD7E\\uD83C\\uDD7F\\uD83C\\uDD8E\\uD83C\\uDD91-\\uD83C\\uDD9A]\\uFE0F?|[\\u0023\\u002A\\u0030-\\u0039]\\uFE0F?\\u20E3|[\\u2194-\\u2199\\u21A9-\\u21AA]\\uFE0F?|[\\u2B05-\\u2B07\\u2B1B\\u2B1C\\u2B50\\u2B55]\\uFE0F?|[\\u2934\\u2935]\\uFE0F?|[\\u3030\\u303D]\\uFE0F?|[\\u3297\\u3299]\\uFE0F?|[\\uD83C\\uDE01\\uD83C\\uDE02\\uD83C\\uDE1A\\uD83C\\uDE2F\\uD83C\\uDE32-\\uD83C\\uDE3A\\uD83C\\uDE50\\uD83C\\uDE51]\\uFE0F?|[\\u203C\\u2049]\\uFE0F?|[\\u25AA\\u25AB\\u25B6\\u25C0\\u25FB-\\u25FE]\\uFE0F?|[\\u00A9\\u00AE]\\uFE0F?|[\\u2122\\u2139]\\uFE0F?|\\uD83C\\uDC04\\uFE0F?|\\uD83C\\uDCCF\\uFE0F?|[\\u231A\\u231B\\u2328\\u23CF\\u23E9-\\u23F3\\u23F8-\\u23FA]\\uFE0F?)");
                }
            }
        }
        return LIZ;
    }

    public static boolean LJIIIZ(char c) {
        if (!Character.isUpperCase(c) && !Character.isLowerCase(c)) {
            return false;
        }
        return true;
    }

    public static String LJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String strTrim = str.trim();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < strTrim.length(); i++) {
            sb.append(C2385271IIw.LIZJ(strTrim.charAt(i)));
        }
        return sb.toString();
    }

    public static String LJFF(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            sb.append(C2385271IIw.LIZJ(str.charAt(i)).charAt(0));
        }
        return sb.toString();
    }

    public static boolean LJII(String str) {
        try {
            Matcher matcher = LIZJ().matcher(str);
            if (matcher.find()) {
                if (str.indexOf(matcher.group()) != 0) {
                    return false;
                }
                return true;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.rel.uit1.CharacterUtil", "isEmojiCharacterFirst", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return false;
    }

    public static boolean LJIIJ(char c) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("[\\p{P}\\p{S}\\p{Z}]").matcher(String.valueOf(c)).matches();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.uit1.CharacterUtil", "isSymbols", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean LJIIIIZZ(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            ArrayList arrayList = new ArrayList();
            Matcher matcher = LIZJ().matcher(str);
            while (matcher.find()) {
                arrayList.add(matcher.group());
                if (arrayList.size() > 3) {
                    return false;
                }
            }
            int length = 0;
            for (int i = 0; i < arrayList.size(); i++) {
                length += ((String) arrayList.get(i)).length();
            }
            if (length == str.length()) {
                if (arrayList.size() > 3) {
                    return false;
                }
                return true;
            }
            Matcher matcher2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(\\[)([^\\[\\]]+)(])").matcher(str);
            while (matcher2.find()) {
                String strGroup = matcher2.group();
                if (EmojiServiceProxy.get().getSmartAdapter().getRealDrawable(context, strGroup) != null) {
                    arrayList.add(strGroup);
                    if (arrayList.size() > 3) {
                        return false;
                    }
                }
            }
            int length2 = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                length2 += ((String) arrayList.get(i2)).length();
            }
            if (length2 != str.length() || arrayList.size() > 3) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.uit1.CharacterUtil", "isEmojiOnly", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static String LIZLLL(String str, String str2, boolean z) {
        if (!TextUtils.isEmpty(str)) {
            char cCharAt = str.charAt(0);
            if (!LJI(cCharAt) && !LJIIIZ(cCharAt)) {
                if (!Character.isDigit(cCharAt) && !LJIIJ(cCharAt) && !LJII(str) && !z) {
                    return str.substring(0, 1);
                }
                return "#";
            }
            String upperCase = LJ(str).substring(0, 1).toUpperCase();
            if (!TextUtils.isEmpty(upperCase)) {
                return upperCase;
            }
            return str.substring(0, 1).toUpperCase();
        }
        return str2;
    }

    public static C962190b2M LIZ(int i, Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(\\[)([^\\[\\]]+)(])").matcher(str);
            String str2 = null;
            while (matcher.find()) {
                String strGroup = matcher.group();
                if (str2 != null && !strGroup.equals(str2)) {
                    return null;
                }
                if (EmojiServiceProxy.get().getSmartAdapter().getRealDrawable(context, strGroup) != null) {
                    arrayList.add(strGroup);
                    if (arrayList.size() > i) {
                        return null;
                    }
                    str2 = strGroup;
                }
            }
            int length = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                length += ((String) arrayList.get(i2)).length();
            }
            if (length != str.length() || arrayList.size() > i) {
                return null;
            }
            return new C962190b2M(arrayList.size(), str2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.uit1.CharacterUtil", "catchSameSmallEmojiData", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static String LIZIZ(String str, String str2, String str3, String str4) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
            if (str.contains(str4)) {
                return str4;
            }
            str4 = LJ(str4).toLowerCase();
            StringBuilder sb = new StringBuilder();
            int iIndexOf = str3.indexOf(str4);
            int iIndexOf2 = str2.indexOf(str4);
            try {
                String strReplaceAll = Pattern.quote(str4).replaceAll(",|，", "[，,]");
                Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(strReplaceAll).matcher(str3);
                if (matcher.find()) {
                    iIndexOf = matcher.start();
                }
                Matcher matcher2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(strReplaceAll).matcher(str2);
                if (matcher2.find()) {
                    iIndexOf2 = matcher2.start();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.uit1.CharacterUtil", "convertPinyinToHanzi", "java/lang/Exception", ProfileManager.VERSION);
                IMLog.LIZLLL("CharacterUtil", "convertPinyinToHanzi", e);
            }
            int i = 0;
            if (iIndexOf2 != -1) {
                int i2 = 0;
                int i3 = 0;
                while (i < str.length()) {
                    int length = C2385271IIw.LIZJ(str.charAt(i)).toLowerCase().length() + i3;
                    if (i3 >= iIndexOf2 && i3 < str4.length() + iIndexOf2) {
                        sb.append(str.charAt(i));
                    } else if (length > iIndexOf2 && length <= str4.length() + iIndexOf2) {
                        sb.append(str.charAt(i));
                    } else if (iIndexOf2 <= i3 || iIndexOf2 >= length) {
                        i++;
                        i3 = length;
                    } else {
                        sb.append(str.charAt(i));
                    }
                    i2++;
                    i++;
                    i3 = length;
                }
                i = i2;
            }
            if (iIndexOf != -1 && iIndexOf < str.length() && str4.length() > i) {
                return str.substring(iIndexOf, Math.min(str.length(), str4.length() + iIndexOf));
            }
            if (!TextUtils.isEmpty(sb.toString())) {
                return sb.toString();
            }
        }
        return str4;
    }
}
