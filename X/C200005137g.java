package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.137g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C200005137g {
    public static float LIZ = -1.0f;
    public static boolean LIZIZ;

    public static C533040Kod LIZ() {
        float f;
        int iLIZ = C13MF.LIZ();
        int iLIZIZ = C13MF.LIZIZ();
        float fLIZJ = C13MF.LIZJ();
        if (LIZIZ) {
            f = LIZ;
        } else {
            try {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem(), "config_screenBrightnessSettingMaximum", "integer", "android") != 0) {
                    LIZ = r3.getInteger(r0);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ut.bri9", "gmaxbri", "java/lang/Exception", ProfileManager.VERSION);
                LIZ = 0.0f;
            }
            LIZIZ = true;
            f = LIZ;
        }
        float f2 = iLIZIZ * 1.0f;
        if (f <= 0.0f) {
            f = 255;
        }
        return new C533040Kod(iLIZ, f2 / f, fLIZJ);
    }
}
