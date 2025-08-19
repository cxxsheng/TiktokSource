package X;

import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogMonitor;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1509, reason: invalid class name */
/* loaded from: classes37.dex */
public final class AnonymousClass1509 {
    public static void LIZ(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("source", str2);
            jSONObject.put(MiPushCommandMessage.KEY_REASON, str);
            LuckyDogMonitor.onMonitorEvent("luckydog_get_time_error", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.tim19.TimeMonitor", "onGetTimeError", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LIZIZ(String str, String str2, String str3) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Uri uri = Uri.parse(str);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("host", uri.getHost()).put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, uri.getPath()).put("environment", str2).put("logid", str3);
            LuckyDogMonitor.onMonitorEvent("luckydog_calibrator_no_time", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.tim19.TimeMonitor", "onResponseNoTime", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
