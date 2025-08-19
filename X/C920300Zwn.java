package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Zwn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C920300Zwn {
    public static void LIZ(JSONObject jSONObject, boolean z) throws JSONException {
        if (!TextUtils.isEmpty("is_success")) {
            try {
                jSONObject.put("is_success", z);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.map.api.ut.JsonUtil", "safePutBoolean", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static void LIZIZ(JSONObject jSONObject, int i) throws JSONException {
        if (!TextUtils.isEmpty("type")) {
            try {
                jSONObject.put("type", i);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.map.api.ut.JsonUtil", "safpuint3", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static void LIZJ(JSONObject jSONObject, long j) throws JSONException {
        if (!TextUtils.isEmpty("duration")) {
            try {
                jSONObject.put("duration", j);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.map.api.ut.JsonUtil", "safpulon", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static void LIZLLL(JSONObject jSONObject, String str, String str2) throws JSONException {
        if (!TextUtils.isEmpty(str)) {
            try {
                jSONObject.put(str, str2);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.map.api.ut.JsonUtil", "safpustr", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
