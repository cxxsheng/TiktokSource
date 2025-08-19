package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11OO, reason: invalid class name */
/* loaded from: classes35.dex */
public class C11OO {
    public long LIZ;
    public long LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public boolean LJFF;
    public C11UI LJI;
    public long LJII;

    public String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZLLL);
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }

    public String toString() throws JSONException {
        int i;
        JSONObject jSONObjectLIZIZ;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("next_interval", this.LIZ);
            jSONObject.put("last_time", this.LIZIZ);
            jSONObject.put("order_id", this.LIZJ);
            jSONObject.put("biz_type", this.LIZLLL);
            jSONObject.put("order_url", this.LJ);
            if (this.LJFF) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("event_v3", i);
            C11UI c11ui = this.LJI;
            if (c11ui == null) {
                jSONObjectLIZIZ = null;
            } else {
                jSONObjectLIZIZ = c11ui.LIZIZ();
            }
            jSONObject.put("download_model", jSONObjectLIZIZ);
            jSONObject.put("order_time", this.LJII);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.orderdownload.ord.mo.GameOrderItem", "tstr", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }
}
