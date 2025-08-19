package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ekq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1105090ekq {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String taskId, String business) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(business, "business");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("taskId", taskId);
        jSONObject.put("event_type", "business_get_data");
        jSONObject.put("business", business);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("biz_undertaking_task_monitor", jSONObject, "com.ss.android.ugc.aweme.task.utils.UnderTakingTaskMonitor", "com.ss.android.ugc.aweme.task.utils.UnderTakingTaskMonitor", "mobBusinessGetData", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZJ(int i, String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("event_type", "query_task_request_result");
        jSONObject.put("code", i);
        jSONObject.put("desc", errorMsg);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("biz_undertaking_task_monitor", jSONObject, "com.ss.android.ugc.aweme.task.utils.UnderTakingTaskMonitor", "com.ss.android.ugc.aweme.task.utils.UnderTakingTaskMonitor", "mobQueryTaskRequestResult", "(ILjava/lang/String;)V", "0");
    }

    public static void LIZLLL(int i, String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("event_type", "refresh_task_request_result");
        jSONObject.put("code", i);
        jSONObject.put("desc", errorMsg);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("biz_undertaking_task_monitor", jSONObject, "com.ss.android.ugc.aweme.task.utils.UnderTakingTaskMonitor", "com.ss.android.ugc.aweme.task.utils.UnderTakingTaskMonitor", "mobRefreshTaskRequestResult", "(ILjava/lang/String;)V", "0");
    }

    public static void LIZIZ(int i, int i2, String str, String str2, String str3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", str);
        jSONObject.put("taskId", str2);
        jSONObject.put("taskState", i);
        jSONObject.put("finishCostTime", i2);
        jSONObject.put("token", str3);
        jSONObject.put("from", 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("biz_undertaking_task_monitor", jSONObject, "com.ss.android.ugc.aweme.task.utils.UnderTakingTaskMonitor", "com.ss.android.ugc.aweme.task.utils.UnderTakingTaskMonitor", "mobEvent", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;I)V", "0");
    }
}
