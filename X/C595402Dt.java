package X;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.regex.Matcher;

/* renamed from: X.02Dt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C595402Dt {
    public static String LIZ(String str, String str2) {
        String strGroup = null;
        try {
            Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(O.C(".*(((", str2, "=[^;]*)|(", str2, "=\"[\";]*))|(", str2, "=.*$)).*")).matcher(str);
            if (!matcher.matches()) {
                return null;
            }
            strGroup = matcher.group(1);
            return strGroup;
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.par.CookieParser", "getSpecialCookie", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            return strGroup;
        }
    }
}
