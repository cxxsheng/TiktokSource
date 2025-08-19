package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0I9q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C466150I9q extends AbstractC466300IAf {
    public int LIZ;
    public Map<String, Long> LIZIZ;
    public int LIZJ;
    public int LIZLLL;

    @Override // X.AbstractC466300IAf
    public final void LIZIZ() {
        this.LIZ = 0;
        this.LIZJ = 0;
        this.LIZLLL = 0;
        this.LIZIZ = null;
    }

    @Override // X.AbstractC466300IAf
    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            Long l = this.LIZIZ.get("ticket_init");
            Long l2 = this.LIZIZ.get("get_ticket");
            Long l3 = this.LIZIZ.get("ticket_handle_response");
            Long l4 = this.LIZIZ.get("ticket_decrypt");
            Long l5 = this.LIZIZ.get("consumer_ticket");
            jSONObject.put("params_for_special", "uc_login");
            jSONObject.put("result", this.LIZLLL);
            jSONObject.put("retry_count", this.LIZJ);
            jSONObject.put("decrypt_code", this.LIZ);
            jSONObject.put("ticket_init", l);
            jSONObject.put("get_ticket", l2);
            jSONObject.put("ticket_handle_response", l3);
            jSONObject.put("ticket_decrypt", l4);
            jSONObject.put("consumer_ticket", l5);
            jSONObject.put("ticket_total_time", l.longValue() + l2.longValue() + l3.longValue() + l4.longValue() + l5.longValue());
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdinstall.ev.VerifyMonitor", "getEventParam", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }
}
