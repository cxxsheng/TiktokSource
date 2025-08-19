package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.HashMap;

/* renamed from: X.0eis, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1103870eis {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(C1103580eiP c1103580eiP, boolean z) {
        C1103550eiM c1103550eiM;
        if (c1103580eiP != null && (c1103550eiM = c1103580eiP.LIZJ) != null && c1103550eiM.LJIIIIZZ() != null) {
            ALog.i("WatchVideoMobUtil", "viewShow");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("incentive_read_progress_bar_show", LIZ(c1103580eiP, z), "com.ss.android.ugc.aweme.task.utils.WatchVideoMobUtil", "com.ss.android.ugc.aweme.task.utils.WatchVideoMobUtil", "viewShow", "(Lcom/ss/android/ugc/aweme/task/commontask/videotask/impl/VideoTask;Z)V", "0");
        }
    }

    public static HashMap LIZ(C1103580eiP c1103580eiP, boolean z) {
        String str;
        String strLIZ;
        String strLIZIZ;
        String str2;
        HashMap map = new HashMap();
        if (AccountProxyService.userService().isLogin()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_login", str);
        C1103420ei9 c1103420ei9LJIIIIZZ = c1103580eiP.LIZJ.LJIIIIZZ();
        String str3 = "";
        if (c1103420ei9LJIIIIZZ == null || (strLIZ = c1103420ei9LJIIIIZZ.LIZ()) == null) {
            strLIZ = "";
        }
        map.put("pendant_id", strLIZ);
        C1103420ei9 c1103420ei9LJIIIIZZ2 = c1103580eiP.LIZJ.LJIIIIZZ();
        if (c1103420ei9LJIIIIZZ2 == null || (strLIZIZ = c1103420ei9LJIIIIZZ2.LIZIZ()) == null) {
            strLIZIZ = "";
        }
        map.put("task_id", strLIZIZ);
        if (z) {
            str2 = "fold";
        } else {
            str2 = "open";
        }
        map.put("body_status", str2);
        int i = C1101860efd.LIZ[c1103580eiP.LJFF.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3 || i == 4 || i == 5) {
                    str3 = "finished";
                }
            } else {
                str3 = "stopped";
            }
        } else {
            str3 = "ongoing";
        }
        map.put("timer_status", str3);
        return map;
    }

    public static void LIZIZ(C1103580eiP c1103580eiP, boolean z, boolean z2) {
        C1103550eiM c1103550eiM;
        String str;
        if (c1103580eiP != null && (c1103550eiM = c1103580eiP.LIZJ) != null && c1103550eiM.LJIIIIZZ() != null) {
            ALog.i("WatchVideoMobUtil", "viewClick");
            HashMap mapLIZ = LIZ(c1103580eiP, z);
            if (z2) {
                str = "pendant";
            } else {
                str = "timer";
            }
            mapLIZ.put("target", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("incentive_read_progress_bar_click", mapLIZ, "com.ss.android.ugc.aweme.task.utils.WatchVideoMobUtil", "com.ss.android.ugc.aweme.task.utils.WatchVideoMobUtil", "viewClick", "(Lcom/ss/android/ugc/aweme/task/commontask/videotask/impl/VideoTask;ZZ)V", "0");
        }
    }
}
