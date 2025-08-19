package X;

import android.os.Build;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0fwi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1150890fwi {
    public static void LIZIZ(int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        LIZ(jSONObject);
        C1158560g95.onMonitorEvent("ug_sdk_luckycat_big_red_packet_show", i, null, jSONObject, null, null);
    }

    public static void LIZJ(int i) {
        JSONObject jSONObject = new JSONObject();
        LIZ(jSONObject);
        C1158560g95.onMonitorEvent("ug_sdk_luckycat_exciting_video_ad", i, null, jSONObject, null, null);
    }

    public static void LIZLLL(int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        LIZ(jSONObject);
        C1158560g95.onMonitorEvent("ug_sdk_luckycat_init", i, null, jSONObject, null, null);
        if (LuckyCatConfigManager.getInstance().isDebug()) {
            C1158560g95.onMonitorEvent("sdk_monitor_inner_ug_sdk_luckycat_init", i, null, jSONObject, null, null);
        }
    }

    public static void LIZ(JSONObject jSONObject) throws JSONException {
        try {
            String deviceId = LuckyCatConfigManager.getInstance().getDeviceId();
            if (!TextUtils.isEmpty(deviceId)) {
                jSONObject.put("ug_did", deviceId);
            }
            int appId = LuckyCatConfigManager.getInstance().getAppId();
            if (!TextUtils.isEmpty(String.valueOf(appId))) {
                jSONObject.put("ug_aid", String.valueOf(appId));
            }
            jSONObject.put("tag", "ug_sdk_luckycat");
            jSONObject.put("ug_v_code", String.valueOf(890100));
            jSONObject.put("ug_v_name", "8.87.0-rc.5");
            jSONObject.put("ug_os_api", String.valueOf(Build.VERSION.SDK_INT));
            jSONObject.put("ug_platform", "android");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.mo.LuckyCatMonitor", "acomp", "org/json/JSONException", ProfileManager.VERSION);
            e.toString();
        }
    }
}
