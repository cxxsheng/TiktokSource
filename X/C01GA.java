package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("player_setting_enable_ab_cache")
/* renamed from: X.01GA, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01GA {
    public static final C01GA LIZ = new C01GA();
    public static boolean LIZIZ;
    public static boolean LIZJ;

    public static boolean LIZ() {
        boolean zLIZ;
        if (LIZIZ) {
            return LIZJ;
        }
        try {
            if (C01GB.LIZ.getValue().booleanValue()) {
                zLIZ = true;
            } else {
                zLIZ = C385001Uv.LJ("ab_repo_cold_boot").LIZ("player_setting_enable_ab_cache", "com/ss/android/ugc/aweme/video/experiment/ABCacheExp", "default", false);
            }
            LIZJ = zLIZ;
            LIZIZ = true;
            return zLIZ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.ex.abc", "isena", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }
}
