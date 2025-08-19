package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ml.common.MLConstants;

/* renamed from: X.13AG, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13AG {
    public static boolean LIZ;
    public static final Object LIZIZ = new Object();
    public static int LIZJ = 0;

    public static boolean LIZ() {
        if (LIZ) {
            return true;
        }
        synchronized (LIZIZ) {
            if (!LIZ) {
                boolean z = false;
                if (LIZJ >= 2) {
                    return false;
                }
                if (MLConstants.debug) {
                    System.currentTimeMillis();
                }
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("bytenn");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("bytennwrapper");
                    z = true;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.byt15.byt16", "locliaiso", "java/lang/Throwable", ProfileManager.VERSION);
                }
                if (MLConstants.debug) {
                    System.currentTimeMillis();
                }
                LIZ = z;
                if (!z) {
                    LIZJ++;
                }
            }
            return LIZ;
        }
    }
}
