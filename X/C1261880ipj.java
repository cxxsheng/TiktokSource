package X;

import com.bytedance.scene.Scene;
import org.json.JSONObject;

/* renamed from: X.0ipj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1261880ipj {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, long j, String str) {
        C1261800ipb c1261800ipb = C1262610iqu.LIZIZ.LIZ;
        if (c1261800ipb != null && c1261800ipb.LIZJ) {
            JSONObject jSONObject = new JSONObject();
            if (str == null) {
                str = "";
            }
            jSONObject.put(Scene.SCENE_SERVICE, str);
            jSONObject.put("stage", i);
            jSONObject.put("duration", j);
            C1261850ipg.LIZJ.LIZ("prf_hprof_dump", jSONObject);
        }
    }
}
