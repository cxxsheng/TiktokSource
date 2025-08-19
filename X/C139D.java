package X;

import com.GlobalProxyLancet;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.random.Random;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.139D, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C139D {
    public static boolean LIZ = false;
    public static float LIZIZ;
    public static int LIZJ;
    public static C139G LIZLLL;

    public static void LIZ(int i, int i2, float f, int i3, float f2, long j) throws JSONException {
        C139G c139g;
        C139G c139g2;
        if (!LIZ || (c139g = LIZLLL) == null) {
            return;
        }
        c139g.LJ = i;
        c139g.LJIIJ = j;
        c139g.LJI = i2;
        c139g.LJIIIIZZ = f;
        c139g.LJII = i3;
        c139g.LJIIIZ = f2;
        if (C200069139s.LIZIZ() && Random.Default.nextFloat() < LIZIZ && (c139g2 = LIZLLL) != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Scene.SCENE_SERVICE, "ohr_android");
            jSONObject.put("duration", c139g2.LJIIJ - c139g2.LIZ);
            jSONObject.put("data_cost", c139g2.LIZIZ);
            jSONObject.put("pre_cost", c139g2.LIZJ);
            jSONObject.put("infer_cost", c139g2.LIZLLL);
            jSONObject.put("success", c139g2.LJ);
            jSONObject.put("sdk_success", c139g2.LJFF);
            jSONObject.put("s_result", String.valueOf(c139g2.LJI));
            jSONObject.put("f_result", Float.valueOf(c139g2.LJIIIIZZ));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("whr_s_result", String.valueOf(c139g2.LJII));
            jSONObject2.put("whr_f_result", Float.valueOf(c139g2.LJIIIZ));
            jSONObject2.put("task_mode", LIZJ);
            jSONObject.put("ext_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("ml_scene_run", jSONObject, "com.ss.android.ugc.aweme.ml.impl.ohr.DataTracker", "com.ss.android.ugc.aweme.ml.impl.ohr.DataTracker", "trackPredictProcess", "()V", "0");
        }
        LIZLLL = null;
    }
}
