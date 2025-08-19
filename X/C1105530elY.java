package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0elY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1105530elY {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, int i2, String target, String taskName, String pushType) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Intrinsics.checkNotNullParameter(pushType, "pushType");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enter_from", "homepage_hot");
        jSONObject.put("results_type", "snackbar");
        if (i != 1) {
            if (i != 2) {
                str = "not_incentive";
            } else {
                str = "coin";
            }
        } else {
            str = "cash";
        }
        jSONObject.put("incentive_type", str);
        jSONObject.put("incentive_amount", i2);
        jSONObject.put("target", target);
        jSONObject.put("task_name", taskName);
        jSONObject.put("push_type", pushType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("notify_guide_results_click", jSONObject, "com.ss.android.ugc.push.permission_dialog.pushnotification.PushReportUtils", "com.ss.android.ugc.push.permission_dialog.pushnotification.PushReportUtils", "mobClickPush", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZIZ(int i, int i2, String type, String taskName, String pushType) {
        String str;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Intrinsics.checkNotNullParameter(pushType, "pushType");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enter_from", "homepage_hot");
        jSONObject.put("results_type", type);
        if (i != 1) {
            if (i != 2) {
                str = "not_incentive";
            } else {
                str = "coin";
            }
        } else {
            str = "cash";
        }
        jSONObject.put("incentive_type", str);
        jSONObject.put("incentive_amount", i2);
        jSONObject.put("task_name", taskName);
        jSONObject.put("push_type", pushType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("notify_guide_results_show", jSONObject, "com.ss.android.ugc.push.permission_dialog.pushnotification.PushReportUtils", "com.ss.android.ugc.push.permission_dialog.pushnotification.PushReportUtils", "mobShowPush", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)V", "0");
    }
}
