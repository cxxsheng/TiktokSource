package X;

import O.O;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.regex.Matcher;

/* renamed from: X.0fpg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1146530fpg {
    public static boolean LIZIZ(String str) {
        int length;
        if (str != null && (length = str.length()) != 0) {
            for (int i = 0; i < length; i++) {
                if (!Character.isWhitespace(str.charAt(i))) {
                    return false;
                }
            }
        }
        return true;
    }

    public static String LIZJ(String str) {
        String strConcat = "";
        if (LIZIZ(str)) {
            return "";
        }
        try {
            Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("([0-9]{2}):([0-9]{2})").matcher(str);
            if (!matcher.find() || matcher.groupCount() != 2) {
                return "";
            }
            String strGroup = matcher.group(1);
            String strGroup2 = matcher.group(2);
            if (!strGroup.equals("00")) {
                strConcat = strGroup.concat("分");
            }
            if (!strGroup2.equals("00")) {
                new StringBuilder();
                return O.C(strConcat, strGroup2, "秒");
            }
            return strConcat;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ut.StringUtils", "transTimeStamp2VoiceText", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "";
        }
    }

    public static boolean LIZ(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return TextUtils.isEmpty(str2);
        }
        return str.equals(str2);
    }
}
