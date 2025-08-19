package X;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IbO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C473870IbO {
    public boolean LIZ;
    public boolean LIZIZ;
    public long LIZJ;
    public String LIZLLL = "";

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("scene_name", this.LIZLLL);
        jSONObject.put("is_blank", this.LIZIZ);
        jSONObject.put("stay_duration", this.LIZJ);
        jSONObject.put("is_abnormal_render", this.LIZ);
        return jSONObject;
    }
}
