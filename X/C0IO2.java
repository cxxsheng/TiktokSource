package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IO2, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IO2 {
    public String LIZ;
    public int LIZIZ;
    public String LIZJ;

    public static JSONObject LIZ(C0IO2 c0io2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("__route__", c0io2.LIZJ);
            jSONObject.put("data", c0io2.LIZ);
            jSONObject.put("__webviewId__", c0io2.LIZIZ);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.deb.app45.AppData", "tj", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }
}
