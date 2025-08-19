package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HyD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C462540HyD {
    public static void onMarketEvent(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("pkgName", str);
            C462600HyJ.LIZ.onEvent("evaluate_jump_market", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.praisedialoglib.ut.EventReportUtil", "onMarketEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void onEvent(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("trigger", str2);
            C462600HyJ.LIZ.onEvent(str, jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.praisedialoglib.ut.EventReportUtil", "oe", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
