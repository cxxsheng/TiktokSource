package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("ad_gap_interactive_duration")
/* renamed from: X.01RN, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01RN {
    public static final boolean LIZIZ() {
        if (LIZ() > 0) {
            return true;
        }
        return false;
    }

    public static final int LIZ() {
        int iLIZJ = 0;
        try {
            iLIZJ = C385001Uv.LJ("ab_repo_cold_boot").LIZJ(0, "ad_gap_interactive_duration", "com/ss/android/ugc/aweme/commercialize/rank/ab/AdGapInteractiveDuration", "ExpGroup1");
            return iLIZJ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.ra.ab.adg1", "gdu", "java/lang/Throwable", ProfileManager.VERSION);
            return iLIZJ;
        }
    }
}
