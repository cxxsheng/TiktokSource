package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.platform.godzilla.plugin.StartType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0IHJ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IHJ {
    public static boolean LIZ;
    public static volatile boolean LIZIZ;

    public static void LIZ() {
        if (LIZ && !LIZIZ) {
            try {
                if (C0IHL.LIZJ != null) {
                    C0IHL.LIZJ.LIZ(StartType.REGISTER_EXCEPTION);
                    LIZIZ = true;
                    return;
                }
                throw new RuntimeException("Godzilla.init() method must be called first");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.god1", "regexc", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }
}
