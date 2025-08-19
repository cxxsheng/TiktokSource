package X;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GXe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class C2338031GXe extends C1GYV {
    public String LIZ;
    public String LIZIZ = C435040Gux.LIZ();
    public String LIZJ = null;
    public String LIZLLL = null;
    public long LJ = 0;
    public String LJFF;
    public JSONObject LJI;
    public long LJII;
    public Boolean LJIIIIZZ;

    @Override // X.C1GYV
    public void LIZ(JSONObject jSONObject) throws JSONException {
        C1GVX.LJIIIIZZ(jSONObject, "navigation_id", this.LIZIZ);
        C1GVX.LJIIIIZZ(jSONObject, "url", this.LIZ);
        C1GVX.LJIIIIZZ(jSONObject, "container_type", this.LIZJ);
        C1GVX.LJI(jSONObject, "click_start", this.LJ);
        C1GVX.LJIIIIZZ(jSONObject, "sdk_version", "1.2.2-rc.3.1-bugfix");
        C1GVX.LJIIIIZZ(jSONObject, "virtual_aid", this.LJFF);
        C1GVX.LJII(jSONObject, "context", this.LJI);
        C1GVX.LJII(jSONObject, "debug_context", new JSONObject());
        long j = this.LJII;
        if (j != 0) {
            C1GVX.LJI(jSONObject, "container_init_ts", j);
        }
        Boolean bool = this.LJIIIIZZ;
        if (bool != null) {
            C1GVX.LJII(jSONObject, "container_reuse", bool);
        }
    }
}
