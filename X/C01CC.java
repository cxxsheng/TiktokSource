package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("app_task_provider_anr_opt_ab")
/* renamed from: X.01CC, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01CC {
    public static final int LIZ;

    static {
        int iLIZJ = 0;
        try {
            iLIZJ = C385001Uv.LJ("ab_repo_cold_boot").LIZJ(0, "app_task_provider_anr_opt_ab", "com/ss/android/ugc/aweme/experiment/AppTaskProviderANROptAB", "default");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.AppTaskProviderANROptAB", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
        }
        LIZ = iLIZJ;
    }
}
