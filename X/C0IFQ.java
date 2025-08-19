package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IFQ, reason: invalid class name */
/* loaded from: classes3.dex */
public class C0IFQ {
    public long LIZ;
    public long LIZIZ;
    public long LIZJ;
    public boolean LIZLLL;
    public int LJ;
    public String LJFF;

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("startTime", this.LIZ);
            jSONObject.put("cost", this.LIZIZ);
            jSONObject.put("delay", this.LIZJ);
            jSONObject.put("isMessage", String.valueOf(this.LIZLLL));
            jSONObject.put("seqNum", this.LJ);
            jSONObject.put("stack", this.LJFF);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.mon.collector.LooperDispatchMonitor$CheckTimeItem", "tj", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }
}
