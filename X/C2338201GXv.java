package X;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GXv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2338201GXv extends C1GYV {
    public long LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public boolean LJ;
    public boolean LJFF;

    @Override // X.C1GYV
    public final void LIZ(JSONObject jSONObject) throws JSONException {
        C1GVX.LJI(jSONObject, "load_start", this.LIZ);
        C1GVX.LJI(jSONObject, "load_finish", this.LIZIZ);
        C1GVX.LJI(jSONObject, "load_failed", 0L);
        C1GVX.LJI(jSONObject, "receive_error", 0L);
        C1GVX.LJI(jSONObject, "first_screen", this.LIZJ);
        C1GVX.LJI(jSONObject, "runtime_ready", this.LIZLLL);
    }
}
