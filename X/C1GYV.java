package X;

import org.json.JSONObject;

/* renamed from: X.1GYV, reason: invalid class name */
/* loaded from: classes48.dex */
public abstract class C1GYV implements InterfaceC2338381GYn {
    public abstract void LIZ(JSONObject jSONObject);

    @Override // X.InterfaceC2338381GYn
    public JSONObject toJsonObject() {
        JSONObject jSONObject = new JSONObject();
        LIZ(jSONObject);
        return jSONObject;
    }
}
