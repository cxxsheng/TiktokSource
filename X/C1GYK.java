package X;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GYK, reason: invalid class name */
/* loaded from: classes48.dex */
public abstract class C1GYK extends C1GYV {
    public final String LIZ;

    @Override // X.C1GYV, X.InterfaceC2338381GYn
    public final JSONObject toJsonObject() throws JSONException {
        JSONObject jsonObject = super.toJsonObject();
        C1GVX.LJIIIIZZ(jsonObject, "event_type", this.LIZ);
        return jsonObject;
    }

    public C1GYK(String str) {
        this.LIZ = str;
    }
}
