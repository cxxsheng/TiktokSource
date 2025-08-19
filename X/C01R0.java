package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("native_class_loader_opt_ab")
/* renamed from: X.01R0, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01R0 {
    public static final boolean LIZ;

    static {
        boolean zLIZ = false;
        try {
            zLIZ = C385001Uv.LJ("ab_repo_cold_boot").LIZ("native_class_loader_opt_ab", "com/ss/android/ugc/aweme/experiment/NativeClassLoaderOptAB", "ExpMira", false);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.NativeClassLoaderOptAB", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
        }
        LIZ = zLIZ;
    }
}
