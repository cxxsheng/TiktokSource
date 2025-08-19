package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.137f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C200004137f {
    public static long LIZIZ;
    public static long LIZLLL;
    public static long LJFF;
    public static long LJII;
    public static boolean LJIIIZ;
    public static int LIZ = -1;
    public static float LIZJ = -1.0f;
    public static float LJ = -1.0f;
    public static int LJI = -1;
    public static float LJIIIIZZ = -1.0f;

    public static int LIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - LIZIZ > 20000) {
            LIZ = C13MF.LIZ();
            LIZIZ = jCurrentTimeMillis;
        }
        return LIZ;
    }

    public static int LIZJ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - LJII > 20000) {
            LJI = C13MF.LIZIZ();
            LJII = jCurrentTimeMillis;
        }
        return LJI;
    }

    public static float LIZIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - LJFF > 20000) {
            int iLIZIZ = C13MF.LIZIZ();
            float fLIZLLL = LIZLLL();
            float f = iLIZIZ * 1.0f;
            if (fLIZLLL <= 0.0f) {
                fLIZLLL = 255;
            }
            LJ = f / fLIZLLL;
            LJFF = jCurrentTimeMillis;
        }
        return LJ;
    }

    public static float LIZLLL() {
        if (LJIIIZ) {
            return LJIIIIZZ;
        }
        try {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem(), "config_screenBrightnessSettingMaximum", "integer", "android") != 0) {
                LJIIIIZZ = r3.getInteger(r0);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.ut.mlb", "gmaxbri", "java/lang/Exception", ProfileManager.VERSION);
            LJIIIIZZ = 0.0f;
        }
        LJIIIZ = true;
        return LJIIIIZZ;
    }
}
