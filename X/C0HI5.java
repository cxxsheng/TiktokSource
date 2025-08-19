package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HI5, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HI5 {
    public static void LIZ(JSONObject jSONObject) {
        Object obj;
        boolean zLJII = C442330HGa.LJII();
        if (zLJII) {
            obj = "Harmony";
        } else {
            obj = "Android";
        }
        try {
            jSONObject.put("os", obj);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dev4.co.HarmonyLoader", "dolo", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (!zLJII) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("os_api", C0H94.LIZ("hw_sc.build.os.apiversion"));
            jSONObject2.put("os_version", C0H94.LIZ("hw_sc.build.platform.version"));
            jSONObject2.put("release_type", C0H94.LIZ("hw_sc.build.os.releasetype"));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dev4.co.HarmonyLoader", "dolo", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        try {
            jSONObject.put("harmony", jSONObject2);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.dev4.co.HarmonyLoader", "dolo", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }
}
