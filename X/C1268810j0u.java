package X;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0j0u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1268810j0u extends C1268820j0v {
    public int LJIIJ;
    public long LJIIJJI;
    public long LJIIL;
    public long LJIILIIL;

    @Override // X.C1268820j0v
    public final void LIZLLL() {
        super.LIZLLL();
        this.LJIIJ = 0;
        this.LJIIJJI = 0L;
        this.LJIIL = 0L;
    }

    public C1268810j0u(int i) {
        super(0);
    }

    @Override // X.C1268820j0v, X.C1268830j0w, X.C1268770j0q
    public final void LIZJ(JSONObject jSONObject) throws JSONException {
        super.LIZJ(jSONObject);
        int i = this.LJI;
        int i2 = 1;
        if (i != 0) {
            if (i == 1 && this.LJ - this.LJII > 200) {
                i2 = 8;
            } else {
                i2 = 9;
                jSONObject.put("LongestGroupMessageCount", this.LJIIJ);
                jSONObject.put("LongestGroupDuration", this.LJIIJJI);
                jSONObject.put("LongestGroupCpuDuration", this.LJIIL);
                jSONObject.put("LongestGroupDelay", this.LJIILIIL);
                jSONObject.put("messageCount", this.LJI);
            }
        }
        String str = this.LIZIZ;
        if (str == null && (str = this.LIZ) == null) {
            str = "no message running";
        }
        jSONObject.put("msg", str);
        jSONObject.put("type", i2);
    }
}
