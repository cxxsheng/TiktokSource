package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("live_init_config_anr_fix_ab")
/* renamed from: X.00za, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C302300za {
    public static final boolean LIZ;

    static {
        boolean zLIZ = false;
        try {
            zLIZ = C385001Uv.LJ("ab_repo_cold_boot").LIZ("live_init_config_anr_fix_ab", "com/ss/android/ugc/aweme/ab/LiveInitConfigAnrFixAB", "default", false);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ab.LiveInitConfigAnrFixAB", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
        }
        LIZ = zLIZ;
    }
}
