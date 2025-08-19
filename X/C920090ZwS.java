package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ZwS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C920090ZwS {
    public static void LIZ(JSONObject jSONObject, String str, int i) {
        if (!TextUtils.isEmpty(str)) {
            try {
                jSONObject.put(str, i);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.p.ut.jso11", "safpuint3", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static void LIZIZ(JSONObject jSONObject, String str, long j) {
        if (!TextUtils.isEmpty(str)) {
            try {
                jSONObject.put(str, j);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.p.ut.jso11", "safpulon", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static void LIZJ(JSONObject jSONObject, String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            try {
                jSONObject.put(str, str2);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.p.ut.jso11", "safpustr", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
