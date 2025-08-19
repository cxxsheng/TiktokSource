package X;

import org.json.JSONObject;

/* renamed from: X.0W9V, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0W9V {
    public final boolean LIZ;
    public final JSONObject LIZIZ;

    public C0W9V(JSONObject jSONObject) {
        this.LIZIZ = jSONObject;
        this.LIZ = jSONObject.optInt("disable_finger_print", 0) > 0;
    }
}
