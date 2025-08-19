package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@ABKey("local_life_live_saas")
/* renamed from: X.01KH, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01KH {
    @JvmStatic
    public static final boolean LIZ() {
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.ex.LiveLifeSaasExperiment", "gva", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (C385001Uv.LJ("ab_repo_cold_boot").LIZJ(0, "local_life_live_saas", "com/ss/android/ugc/aweme/live/experiment/LiveLifeSaasExperiment", "ExpGroup2") != 1) {
            return false;
        }
        return true;
    }
}
