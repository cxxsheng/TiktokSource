package X;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.187Y, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C187Y extends C187Z {
    public final int LIZIZ;

    public C187Y(int i, long j) throws JSONException {
        super("msg");
        this.LIZIZ = i;
        JSONObject jSONObject = this.LIZ;
        jSONObject.put("msg_type", i);
        jSONObject.put("msg_id", j);
    }
}
