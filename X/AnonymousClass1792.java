package X;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1792, reason: invalid class name */
/* loaded from: classes39.dex */
public final class AnonymousClass1792 {
    public final JSONObject LIZ = new JSONObject();
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public int LJ;

    public final void LIZJ() {
        this.LIZIZ = System.currentTimeMillis();
    }

    public final void LIZIZ() throws JSONException {
        if (this.LIZIZ != 0 && this.LIZJ != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.LIZLLL = jCurrentTimeMillis;
            this.LIZ.put("draw_time", jCurrentTimeMillis - this.LIZJ);
            long j = this.LIZLLL - this.LIZIZ;
            if (this.LJ == 0) {
                C936910aNa.LJIIJ("ttlive_pk_performance_fetch_invite_list_time", 0, j, this.LIZ);
                this.LIZIZ = 0L;
                this.LIZJ = 0L;
            }
        }
    }

    public final void LIZ(int i) throws JSONException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LIZJ = jCurrentTimeMillis;
        long j = this.LIZIZ;
        if (j == 0) {
            return;
        }
        this.LIZ.put("reqeust_time", jCurrentTimeMillis - j);
        this.LJ = i;
        if (i == 1) {
            C936910aNa.LJIIJJI("ttlive_pk_performance_fetch_invite_list_time", 1, null, this.LIZ);
            this.LIZIZ = 0L;
        }
    }
}
