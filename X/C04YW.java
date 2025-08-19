package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.04YW, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04YW {
    public static JSONObject LIZ(long j) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("duration", j);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.mon.liv358", "duj", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }
}
