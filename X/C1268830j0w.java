package X;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0j0w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1268830j0w extends C1268770j0q {
    public long LJ;
    public long LJFF;

    @Override // X.C1268770j0q
    public void LIZJ(JSONObject jSONObject) throws JSONException {
        super.LIZJ(jSONObject);
        jSONObject.put("duration", this.LJ);
        jSONObject.put("cpuDuration", this.LJFF);
    }
}
