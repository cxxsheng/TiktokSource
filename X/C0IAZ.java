package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IAZ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IAZ extends AbstractC466300IAf {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public long LIZLLL;

    @Override // X.AbstractC466300IAf
    public final void LIZIZ() {
        this.LIZ = 0;
        this.LIZIZ = 0;
        this.LIZJ = 0;
        this.LIZLLL = 0L;
    }

    @Override // X.AbstractC466300IAf
    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("params_for_special", "uc_login");
            jSONObject.put("duration", this.LIZLLL);
            jSONObject.put("type", this.LIZ);
            jSONObject.put("state", this.LIZIZ);
            jSONObject.put("flag", this.LIZJ);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdinstall.ev.ParamsMonitor", "getEventParam", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }
}
