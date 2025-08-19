package X;

import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0uVz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1710920uVz {
    public int LIZ;
    public int LIZIZ;
    public final int LIZJ;
    public int LIZLLL;
    public int LJ;
    public final int LJFF;
    public boolean LJI;
    public boolean LJII;
    public Map<String, String> LJIIIIZZ;

    public final int LIZ() {
        return this.LJFF;
    }

    public final boolean LIZIZ() {
        return this.LJI;
    }

    public final JSONObject LIZJ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("msgType", this.LIZ);
        jSONObject.put("aweType", this.LIZIZ);
        jSONObject.put("createDuration", this.LIZJ);
        jSONObject.put("bindDuration", this.LIZLLL);
        jSONObject.put("position", this.LJ);
        jSONObject.put("create_from", this.LJFF);
        jSONObject.put("use_cell_mode", this.LJI);
        jSONObject.put("use_holder_cached", this.LJII);
        Map<String, String> map = this.LJIIIIZZ;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        }
        return jSONObject;
    }

    public C1710920uVz(int i, int i2, int i3) {
        this.LIZJ = i2;
        this.LJFF = i3;
    }
}
