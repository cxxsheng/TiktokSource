package X;

import com.bytedance.lynx.hybrid.param.LoadSession;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0NB0, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NB0 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C593900NAz a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;

    public C0NB0(C593900NAz c593900NAz, String str, long j) {
        this.a = c593900NAz;
        this.b = str;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        long jLongValue;
        LoadSession loadSession = this.a.LIZJ;
        C590410Myy c590410Myy = C590410Myy.LIZ;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", "true");
        jSONObject.put("is_timeout", "false");
        Boolean resMemory = loadSession.getResMemory();
        if (resMemory != null) {
            jSONObject.put("res_cache", String.valueOf(resMemory.booleanValue()));
        }
        JSONObject jSONObject2 = new JSONObject();
        C593900NAz c593900NAz = this.a;
        long j = this.c;
        Long l = c593900NAz.LIZLLL;
        if (l != null) {
            jLongValue = l.longValue() - c593900NAz.LIZ;
        } else {
            jLongValue = -1;
        }
        jSONObject2.put("timing_lynxservice_init", jLongValue);
        Long l2 = c593900NAz.LJ;
        if (l2 != null) {
            long jLongValue2 = l2.longValue();
            jSONObject2.put("timing_init_eccard_load_start", jLongValue2 - c593900NAz.LIZ);
            Long l3 = c593900NAz.LIZLLL;
            if (l3 != null) {
                jSONObject2.put("timing_eccard_load_start", jLongValue2 - l3.longValue());
            }
        }
        Long resourceLoadDuration = loadSession.getResourceLoadDuration();
        if (resourceLoadDuration != null) {
            jSONObject2.put("timing_load_resource", resourceLoadDuration.longValue());
        }
        Long readTemplateStreamCost = loadSession.getReadTemplateStreamCost();
        if (readTemplateStreamCost != null) {
            jSONObject2.put("timing_read_template", readTemplateStreamCost.longValue());
        }
        Long renderTemplateMainThreadCost = loadSession.getRenderTemplateMainThreadCost();
        if (renderTemplateMainThreadCost != null) {
            jSONObject2.put("timing_load_template", renderTemplateMainThreadCost.longValue());
        }
        Long init2StartRenderDuration = loadSession.getInit2StartRenderDuration();
        if (init2StartRenderDuration != null) {
            jSONObject2.put("timing_init_load_start", init2StartRenderDuration.longValue());
        }
        jSONObject2.put("render_duration", j - c593900NAz.LIZ);
        C593900NAz c593900NAz2 = this.a;
        String str = this.b;
        c590410Myy.getClass();
        JSONObject jSONObject3 = new JSONObject();
        if (str != null) {
            jSONObject3.putOpt("schema", str);
            jSONObject3.putOpt("item_type", Integer.valueOf(c593900NAz2.LIZIZ));
        }
        C590410Myy.LIZ("ec_lynx_card_render_result", jSONObject, jSONObject2, jSONObject3);
    }
}
