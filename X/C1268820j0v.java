package X;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0j0v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1268820j0v extends C1268850j0y {
    public long LJII;
    public long LJIIIIZZ;
    public int LJIIIZ;

    public void LIZLLL() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = Long.MAX_VALUE;
        this.LIZLLL = -1;
        this.LJ = 0L;
        this.LJFF = 0L;
        this.LJI = 0;
        this.LJII = 0L;
        this.LJIIIIZZ = 0L;
        this.LJIIIZ = 0;
    }

    public C1268820j0v(int i) {
        super(0);
    }

    @Override // X.C1268830j0w, X.C1268770j0q
    public void LIZJ(JSONObject jSONObject) throws JSONException {
        super.LIZJ(jSONObject);
        if (this.LJIIIZ != 0) {
            jSONObject.put("idleDuration", this.LJII);
            jSONObject.put("idleCpuDuration", this.LJIIIIZZ);
            jSONObject.put("idleCount", this.LJIIIZ);
        }
    }
}
