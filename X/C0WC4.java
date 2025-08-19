package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* renamed from: X.0WC4, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WC4 {
    public String LIZ;
    public JSONObject LIZIZ;

    public static C0WC4 LIZ(String str) {
        try {
            C0WC4 c0wc4 = new C0WC4();
            JSONObject jSONObject = new JSONObject(str);
            c0wc4.LIZ = jSONObject.optString("__callback_id");
            jSONObject.optString("func");
            c0wc4.LIZIZ = jSONObject.optJSONObject("__params");
            jSONObject.optString("JSSDK");
            return c0wc4;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.fee63.we.Js2JavaMsg", "parser", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }
}
