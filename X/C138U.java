package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Map;
import kotlin.random.Random;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.138U, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C138U {
    public static final /* synthetic */ int LJIILL = 0;
    public final String LIZ = "har_android";
    public boolean LIZIZ = false;
    public float LIZJ = 1.0f;
    public final C138V LIZLLL = new C138V();
    public int LJ = -1;
    public int LJFF = -1;
    public int LJI = -999;
    public final C138V LJII = new C138V();
    public final C138V LJIIIIZZ = new C138V();
    public final C138V LJIIIZ = new C138V();
    public int LJIIJ = -1;
    public int LJIIJJI = -1;
    public String LJIIL;
    public Float LJIILIIL;
    public C138T LJIILJJIL;

    public final void LIZ(int i, int i2, Map<String, Float> map) throws JSONException {
        if (!this.LIZIZ) {
            return;
        }
        this.LJII.LIZIZ = System.currentTimeMillis();
        String strValueOf = String.valueOf(i2);
        boolean z = true;
        if (map != null && (!map.isEmpty())) {
            this.LJIIL = strValueOf;
            if (map.containsKey(strValueOf)) {
                this.LJIILIIL = map.get(strValueOf);
            }
        }
        this.LJIIJ = i;
        if (!C200069139s.LIZIZ() || Random.Default.nextFloat() >= this.LIZJ) {
            z = false;
        }
        if (z) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(Scene.SCENE_SERVICE, this.LIZ);
                jSONObject.put("duration", Float.valueOf(this.LJII.LIZ()));
                jSONObject.put("pre_cost", Float.valueOf(this.LJIIIIZZ.LIZ()));
                jSONObject.put("infer_cost", Float.valueOf(this.LJIIIZ.LIZ()));
                jSONObject.put("success", this.LJIIJ);
                jSONObject.put("sdk_success", this.LJIIJJI);
                String str = this.LJIIL;
                if (str != null) {
                    jSONObject.put("s_result", str);
                }
                Float f = this.LJIILIIL;
                if (f != null) {
                    jSONObject.put("f_result", Float.valueOf(f.floatValue()));
                }
                C138T c138t = this.LJIILJJIL;
                if (c138t != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("activity_label", c138t.LIZ);
                    jSONObject2.put("activity_confidence", Float.valueOf(c138t.LIZIZ));
                    jSONObject2.put("orientation_label", c138t.LIZJ);
                    jSONObject2.put("orientation_confidence", Float.valueOf(c138t.LIZLLL));
                    jSONObject.put("ext_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.im.har2.dat28", "chandrrumod", "org/json/JSONException", ProfileManager.VERSION);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("ml_scene_run", jSONObject, "com.ss.android.ugc.aweme.ml.impl.har.DataTracker", "com.ss.android.ugc.aweme.ml.impl.har.DataTracker", "checkAndReportRunMonitorData", "()V", "0");
            this.LJIILJJIL = null;
        }
        C138V c138v = this.LJII;
        c138v.LIZIZ = -1L;
        c138v.LIZ = -1L;
        C138V c138v2 = this.LJIIIIZZ;
        c138v2.LIZIZ = -1L;
        c138v2.LIZ = -1L;
        C138V c138v3 = this.LJIIIZ;
        c138v3.LIZIZ = -1L;
        c138v3.LIZ = -1L;
        this.LJIIJ = -1;
        this.LJIIL = null;
        this.LJIILIIL = null;
    }
}
