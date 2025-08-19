package X;

import O.O;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1F3j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2304801F3j {
    public static final boolean LIZIZ;
    public static final C2304801F3j LIZJ = new C2304801F3j();
    public Context LIZ;

    static {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("bmf_hydra_lite");
            LIZIZ = true;
            C461620Hwj.LIZ("[VideoSuperResolution] bmf_hydra_lite so libraries are initialized. version = 3.22.0");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bmf_mods_lite.com.SoLoader", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            C461620Hwj.LIZIZ(O.C("[VideoSuperResolution] bmf_hydra_lite so libraries are NOT initialized. version = 3.22.0 error msg = ", th.getMessage()));
            LIZIZ = false;
        }
    }
}
