package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("ad_gap_interactive_detail_num")
/* renamed from: X.01JJ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01JJ {
    public static final int LIZ() {
        int iLIZJ = 6;
        try {
            iLIZJ = C385001Uv.LJ("ab_repo_cold_boot").LIZJ(6, "ad_gap_interactive_detail_num", "com/ss/android/ugc/aweme/commercialize/rank/ab/AdGapInteractiveDetailNum", "ExpGroup1");
            return iLIZJ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.ra.ab.adg2", "gini1si", "java/lang/Throwable", ProfileManager.VERSION);
            return iLIZJ;
        }
    }
}
