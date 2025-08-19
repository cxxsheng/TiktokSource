package X;

import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0gC7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1160440gC7 {
    public static void LIZJ(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("status", str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.stepcounter.im.mo.PedometerEvent", "sendSystemInit", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C1160500gCD.LIZ.onAppLogEvent("ug_sdk_pedometer_system_init_new", jSONObject);
    }

    public static void LIZIZ(String str, boolean z) {
        int i;
        JSONObject jSONObject = new JSONObject();
        if (z) {
            i = 1;
        } else {
            i = 0;
        }
        try {
            jSONObject.put("is_support", i);
            jSONObject.put(MiPushCommandMessage.KEY_REASON, str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.stepcounter.im.mo.PedometerEvent", "sendPedometerSupportEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C1160500gCD.LIZ.onAppLogEvent("ug_sdk_pedometer_support_status", jSONObject);
    }

    public static void LIZ(int i, int i2, boolean z, boolean z2) {
        int i3;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("today_step", i);
            jSONObject.put("today_start_step", i2);
            jSONObject.put("is_new_day", z2);
            if (z) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            jSONObject.put("sensor_working", i3);
            jSONObject.put("support_type", "system");
            C1160460gC9 c1160460gC9 = C1160480gCB.LIZ;
            jSONObject.put("pedometer_server_time", String.valueOf(c1160460gC9.LIZ()));
            jSONObject.put("pedometer_current_time", String.valueOf(System.currentTimeMillis()));
            jSONObject.put("pedometer_response_time", String.valueOf(c1160460gC9.LIZJ));
            jSONObject.put("pedometer_response_timestamp", String.valueOf(c1160460gC9.LIZIZ));
            jSONObject.put("pedometer_current_timestamp", String.valueOf(SystemClock.elapsedRealtime()));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.stepcounter.im.mo.PedometerEvent", "sendGetSystemTodayStepEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C1160470gCA.LIZ("sendGetSystemTodayStepEvent", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        C1160500gCD.LIZ.onAppLogEvent("ug_sdk_pedometer_get_today_step_event", jSONObject);
    }
}
