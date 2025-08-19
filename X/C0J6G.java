package X;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0J6G, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J6G {
    public Boolean LIZ;
    public Long LIZIZ;
    public Long LIZJ;

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Boolean bool = this.LIZ;
        if (bool != null) {
            jSONObject.put("is_off", bool.booleanValue());
        }
        Long l = this.LIZIZ;
        if (l != null) {
            jSONObject.put("daily_rec", l.longValue());
        }
        Long l2 = this.LIZJ;
        if (l2 != null) {
            jSONObject.put("msg_interval", l2.longValue());
        }
        return jSONObject;
    }
}
