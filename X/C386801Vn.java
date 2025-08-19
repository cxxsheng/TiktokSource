package X;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;

@SettingsKey("timon_ab_enable")
/* renamed from: X.01Vn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C386801Vn {

    @Group(isDefault = true)
    public static final int LIZ;

    static {
        Keva.getRepo("forbidden_keep_alive");
        LIZ = 7;
    }

    public static boolean LIZIZ() {
        if ((C385001Uv.LJ("ab_repo_cold_boot").LIZJ(LIZ, "timon_ab_enable", "com/ss/android/ugc/aweme/legoImp/task/TimonAB", "ExpGroup2") & 8) > 0) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ() {
        if ((C385001Uv.LJ("ab_repo_cold_boot").LIZJ(LIZ, "timon_ab_enable", "com/ss/android/ugc/aweme/legoImp/task/TimonAB", "ExpGroup2") & 2) > 0) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL() {
        if ((C385001Uv.LJ("ab_repo_cold_boot").LIZJ(LIZ, "timon_ab_enable", "com/ss/android/ugc/aweme/legoImp/task/TimonAB", "ExpGroup2") & 4) > 0) {
            return true;
        }
        return false;
    }

    public static boolean LIZ() {
        int iLIZJ = C385001Uv.LJ("ab_repo_cold_boot").LIZJ(LIZ, "timon_ab_enable", "com/ss/android/ugc/aweme/legoImp/task/TimonAB", "ExpGroup2");
        IMLog.LIZ("timon_ab_enable = " + iLIZJ);
        if ((iLIZJ & 1) > 0) {
            return true;
        }
        return false;
    }
}
