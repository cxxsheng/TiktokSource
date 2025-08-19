package X;

import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogAppLog;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1502, reason: invalid class name */
/* loaded from: classes37.dex */
public final class AnonymousClass1502 {
    public static final AnonymousClass1502 LIZ = new AnonymousClass1502();

    public final void onActivationPopupOrPendantClickEvent(JSONObject jSONObject) throws JSONException {
        jSONObject.put("params_for_activity", "ug_activity");
        LuckyDogAppLog.onAppLogEvent("dplan_task_click", jSONObject);
    }

    public final void onReturnWidgetClickEvent(String str) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("to_app_id", LuckyDogApiConfigManager.INSTANCE.getAppId());
        jSONObject.put("activity_name", str);
        jSONObject.put("params_for_activity", "ug_activity");
        LuckyDogAppLog.onAppLogEvent("return_widget_click", jSONObject);
    }

    public final void onReturnWidgetShowEvent(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("to_app_id", LuckyDogApiConfigManager.INSTANCE.getAppId());
        jSONObject.put("activity_name", str);
        jSONObject.put("params_for_activity", "ug_activity");
        LuckyDogAppLog.onAppLogEvent("return_widget_show", jSONObject);
    }

    public final void onTimerPendantClickEvent(String str, String str2, String str3, String str4, String str5, String str6) throws JSONException {
        JSONObject jSONObjectLIZ = LIZ(str, str2, str3, str4, str5, str6);
        jSONObjectLIZ.put("params_for_activity", "ug_activity");
        LuckyDogAppLog.onAppLogEvent("activepage_task_click", jSONObjectLIZ);
    }

    public final void onTimerPendantShowEvent(String str, String str2, String str3, String str4, String str5, String str6) {
        JSONObject jSONObjectLIZ = LIZ(str, str2, str3, str4, str5, str6);
        jSONObjectLIZ.put("params_for_activity", "ug_activity");
        LuckyDogAppLog.onAppLogEvent("activepage_task_show", jSONObjectLIZ);
    }

    public static JSONObject LIZ(String str, String str2, String str3, String str4, String str5, String str6) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (str == null) {
            str = "";
        }
        jSONObject.put("activity_name", str);
        if (str2 == null) {
            str2 = "";
        }
        jSONObject.put("enter_from", str2);
        if (str3 == null) {
            str3 = "";
        }
        jSONObject.put("task_id", str3);
        if (str4 == null) {
            str4 = "";
        }
        jSONObject.put("task_name", str4);
        if (str5 == null) {
            str5 = "";
        }
        jSONObject.put("position", str5);
        if (str6 == null) {
            str6 = "";
        }
        jSONObject.put("task_status", str6);
        return jSONObject;
    }
}
