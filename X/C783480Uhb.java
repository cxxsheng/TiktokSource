package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.librarian.Librarian;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Uhb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C783480Uhb {
    public static volatile boolean LIZ;

    public static boolean LIZ(Context context) {
        if (LIZ) {
            return true;
        }
        synchronized (C783480Uhb.class) {
            if (LIZ) {
                return true;
            }
            try {
                if (context == null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("osfix");
                } else {
                    Librarian.LJ(context, "osfix");
                }
                LIZ = true;
                return true;
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.b.osfix.SoLoader", "loadOptimizerLibrary", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                return false;
            }
        }
    }
}
