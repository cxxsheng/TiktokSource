package X;

import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;

@SettingsKey("enable_api_control")
/* renamed from: X.01Vl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C386601Vl {
    public static boolean LIZ() {
        int iLIZJ = C385001Uv.LJ("ab_repo_cold_boot").LIZJ(1, "enable_api_control", "com/ss/android/ugc/aweme/legoImp/task/ApiControlSetting", "ExpGroup2");
        IMLog.LIZ("enable_api_control = " + iLIZJ);
        if (iLIZJ == 1) {
            return true;
        }
        return false;
    }
}
