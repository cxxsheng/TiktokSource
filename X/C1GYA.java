package X;

import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.1GYA, reason: invalid class name */
/* loaded from: classes48.dex */
public class C1GYA extends AbstractC2338291GYe {
    public final JSONArray LIZJ;

    @Override // X.AbstractC2338291GYe
    public final void LIZIZ() {
        this.LIZIZ = false;
    }

    public C1GYA() {
        super("falconPerf");
        this.LIZJ = new JSONArray();
    }

    @Override // X.C1GYV
    public final void LIZ(JSONObject jSONObject) {
        C1GVX.LJII(jSONObject, "resource_list", this.LIZJ);
    }
}
