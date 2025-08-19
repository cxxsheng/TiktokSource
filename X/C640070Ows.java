package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0Ows, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C640070Ows {
    public final List<C640080Owt> LIZ = new ArrayList();

    public final int LIZJ() {
        int size;
        synchronized (this.LIZ) {
            LIZLLL(System.currentTimeMillis());
            size = ((ArrayList) this.LIZ).size();
        }
        return size;
    }

    public final double LIZIZ() {
        synchronized (this.LIZ) {
            LIZLLL(System.currentTimeMillis());
            Iterator it = ((ArrayList) this.LIZ).iterator();
            double d = 0.0d;
            while (it.hasNext()) {
                d += ((C640080Owt) it.next()).LIZ;
            }
            if (((ArrayList) this.LIZ).size() <= 0) {
                return 0.0d;
            }
            return d / ((ArrayList) this.LIZ).size();
        }
    }

    public final void LIZ(double d) {
        synchronized (this.LIZ) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            LIZLLL(jCurrentTimeMillis);
            ((ArrayList) this.LIZ).add(new C640080Owt(d, jCurrentTimeMillis));
        }
    }

    public final void LIZLLL(long j) {
        long j2 = j - 1000;
        while (!((ArrayList) this.LIZ).isEmpty() && ((C640080Owt) ((ArrayList) this.LIZ).get(0)).LIZIZ < j2) {
            ((ArrayList) this.LIZ).remove(0);
        }
    }
}
