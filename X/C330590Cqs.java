package X;

import com.bytedance.android.ec.core.monitor.ECMonitorService;
import com.bytedance.scene.Scene;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Cqs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C330590Cqs {
    public final int LIZ;
    public Long LIZIZ;
    public Long LIZJ;
    public boolean LIZLLL;

    public final void LIZ() throws JSONException {
        long jLongValue;
        if (!this.LIZLLL && this.LIZIZ != null && this.LIZJ != null) {
            this.LIZLLL = true;
            JSONObject jSONObject = new JSONObject();
            Long l = this.LIZJ;
            long jLongValue2 = 0;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            Long l2 = this.LIZIZ;
            if (l2 != null) {
                jLongValue2 = l2.longValue();
            }
            jSONObject.put("load_duration", jLongValue - jLongValue2);
            jSONObject.put(Scene.SCENE_SERVICE, "head");
            jSONObject.put("position", this.LIZ);
            ECMonitorService.Companion.monitorEvent("ec_pdp_image_monitor", jSONObject, null, null);
        }
    }

    public C330590Cqs(int i) {
        this.LIZ = i;
    }
}
