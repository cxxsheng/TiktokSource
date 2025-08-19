package X;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.02T0, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02T0 {
    public static boolean LIZ(String str, String str2) {
        try {
            if (str != null && str2 != null) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(str2).matcher(str).find();
            }
            C0HZA.LJIIIZ("PatternUtils", O.C("[inputMatchRegText]return false because  input or reg is null,input:", str, " reg:", str2));
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.ut.PatternUtils", "inputMatchRegText", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJFF("PatternUtils", "[match]inputMatchRegText match exception ", th);
            return false;
        }
    }
}
