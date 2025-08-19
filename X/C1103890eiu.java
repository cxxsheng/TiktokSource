package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0eiu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1103890eiu {
    public static JSONObject LIZIZ(C1103900eiv c1103900eiv) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("activity_name", c1103900eiv.LIZ);
        jSONObject.put("task_id", c1103900eiv.LIZIZ);
        jSONObject.put("campaign_task_type", c1103900eiv.LIZJ);
        jSONObject.put("is_cache", String.valueOf(c1103900eiv.LIZLLL));
        return jSONObject;
    }

    public static HashMap LIZJ(C1103900eiv c1103900eiv) {
        HashMap map = new HashMap();
        map.put("activity_name", c1103900eiv.LIZ);
        map.put("task_id", c1103900eiv.LIZIZ);
        map.put("campaign_task_type", c1103900eiv.LIZJ);
        map.put("is_cache", String.valueOf(c1103900eiv.LIZLLL));
        return map;
    }

    public static C1103900eiv LIZLLL(C1103580eiP c1103580eiP) {
        String str = "";
        if (c1103580eiP == null) {
            return new C1103900eiv("", "", "", false);
        }
        String strLIZLLL = c1103580eiP.LIZIZ.LIZLLL();
        if (strLIZLLL == null) {
            strLIZLLL = "";
        }
        String strLJI = c1103580eiP.LIZIZ.LJI();
        if (strLJI == null) {
            strLJI = "";
        }
        String strLJIIIZ = c1103580eiP.LIZIZ.LJIIIZ();
        if (strLJIIIZ != null) {
            str = strLJIIIZ;
        }
        return new C1103900eiv(strLIZLLL, strLJI, str, c1103580eiP.LIZLLL);
    }

    public static void LJI(C1103900eiv bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on taskStartSuccess:");
        sb.append(bean);
        ALog.i("TaskSystemMonitor", StringBuilderCache.release(sb));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("activity_task_monitor_open_success", LIZJ(bean), "com.ss.android.ugc.aweme.task.utils.TaskSystemMonitor", "com.ss.android.ugc.aweme.task.utils.TaskSystemMonitor$Companion", "taskStartSuccess", "(Lcom/ss/android/ugc/aweme/task/core/model/ReportBean;)V", "0");
        C1158550g94.LIZ("activity_task_monitor_open_success", LIZIZ(bean), null, 26);
    }

    public static void LJ(C1103900eiv bean, String reason) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        Intrinsics.checkNotNullParameter(reason, "reason");
        ALog.i("TaskSystemMonitor", "on taskFinishFail:" + bean + ",reason:" + reason);
        HashMap mapLIZJ = LIZJ(bean);
        mapLIZJ.put(MiPushCommandMessage.KEY_REASON, reason);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("activity_task_monitor_runtime_error", mapLIZJ, "com.ss.android.ugc.aweme.task.utils.TaskSystemMonitor", "com.ss.android.ugc.aweme.task.utils.TaskSystemMonitor$Companion", "taskFinishFail", "(Lcom/ss/android/ugc/aweme/task/core/model/ReportBean;Ljava/lang/String;)V", "0");
    }

    public static void LJFF(C1103900eiv bean, String reason) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on taskStartFail:");
        sb.append(bean);
        sb.append(",reason:");
        sb.append(reason);
        ALog.i("TaskSystemMonitor", StringBuilderCache.release(sb));
        HashMap mapLIZJ = LIZJ(bean);
        mapLIZJ.put(MiPushCommandMessage.KEY_REASON, reason);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("activity_task_monitor_open_fail", mapLIZJ, "com.ss.android.ugc.aweme.task.utils.TaskSystemMonitor", "com.ss.android.ugc.aweme.task.utils.TaskSystemMonitor$Companion", "taskStartFail", "(Lcom/ss/android/ugc/aweme/task/core/model/ReportBean;Ljava/lang/String;)V", "0");
        JSONObject jSONObjectLIZIZ = LIZIZ(bean);
        jSONObjectLIZIZ.put(MiPushCommandMessage.KEY_REASON, reason);
        C1158550g94.LIZ("activity_task_monitor_open_fail", jSONObjectLIZIZ, null, 26);
    }

    public static void LIZ(C1103900eiv bean, String cache_type, String token) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        Intrinsics.checkNotNullParameter(cache_type, "cache_type");
        Intrinsics.checkNotNullParameter(token, "token");
        ArrayList<String> arrayList = C1103910eiw.LIZ;
        if (arrayList.contains(token)) {
            ALog.i("TaskSystemMonitor", "on cacheTask repeat");
            return;
        }
        arrayList.add(token);
        ALog.i("TaskSystemMonitor", "on cacheTask:" + bean + ",cache_type:" + cache_type);
        HashMap mapLIZJ = LIZJ(bean);
        mapLIZJ.put("cache_type", cache_type);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("activity_task_monitor_cache", mapLIZJ, "com.ss.android.ugc.aweme.task.utils.TaskSystemMonitor", "com.ss.android.ugc.aweme.task.utils.TaskSystemMonitor$Companion", "cacheTask", "(Lcom/ss/android/ugc/aweme/task/core/model/ReportBean;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJII(C1103900eiv bean, String going, String token) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        Intrinsics.checkNotNullParameter(going, "going");
        Intrinsics.checkNotNullParameter(token, "token");
        ALog.i("TaskSystemMonitor", "on taskViewClick:" + bean + ",going:" + going);
        HashMap mapLIZJ = LIZJ(bean);
        mapLIZJ.put("going", going);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("activity_task_monitor_view_click", mapLIZJ, "com.ss.android.ugc.aweme.task.utils.TaskSystemMonitor", "com.ss.android.ugc.aweme.task.utils.TaskSystemMonitor$Companion", "taskViewClick", "(Lcom/ss/android/ugc/aweme/task/core/model/ReportBean;Ljava/lang/String;Ljava/lang/String;)V", "0");
        C1103910eiw.LIZIZ.add(token);
    }
}
