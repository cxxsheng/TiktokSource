package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.json.JSONObject;

/* renamed from: X.0Gtn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C434320Gtn {
    public int LIZ = -1;
    public int LIZIZ = -1;
    public int LIZJ = -1;
    public long LIZLLL = -1;
    public final List<C434450Gu0> LJ = new ArrayList();
    public final List<C434450Gu0> LJFF = new ArrayList();

    public final int LIZIZ() {
        int i = this.LIZIZ;
        int i2 = 0;
        if (i <= 0) {
            return 0;
        }
        List<C434450Gu0> list = this.LJ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Objects.requireNonNull(list);
        synchronized (list) {
            Iterator<C434450Gu0> it = list.iterator();
            while (it.hasNext()) {
                if (jCurrentTimeMillis - it.next().LIZIZ <= i) {
                    i2++;
                }
            }
        }
        return i2;
    }

    public final long LIZJ() {
        int i = this.LIZIZ;
        long j = 0;
        if (i <= 0) {
            return 0L;
        }
        List<C434450Gu0> list = this.LJ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Objects.requireNonNull(list);
        synchronized (list) {
            for (C434450Gu0 c434450Gu0 : list) {
                if (jCurrentTimeMillis - c434450Gu0.LIZIZ <= i) {
                    j += c434450Gu0.LIZ;
                }
            }
        }
        return j;
    }

    public final void LIZ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.LIZ = jSONObject.optInt("enable", -1);
        this.LIZIZ = jSONObject.optInt("period", -1);
        this.LIZJ = jSONObject.optInt("count", -1);
        this.LIZLLL = jSONObject.optLong("time", -1L);
    }
}
