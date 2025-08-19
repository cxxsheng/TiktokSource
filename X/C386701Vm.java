package X;

import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;

@SettingsKey("timon_pipeline_enable")
/* renamed from: X.01Vm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C386701Vm {
    public static boolean LIZ() {
        int iLIZJ = C385001Uv.LJ("ab_repo_cold_boot").LIZJ(1, "timon_pipeline_enable", "com/ss/android/ugc/aweme/legoImp/task/TimonTask$TimonPipelineEnable", "ExpGroup2");
        IMLog.LIZ("timon_pipeline_enable = " + iLIZJ);
        if (iLIZJ == 1) {
            return true;
        }
        return false;
    }
}
