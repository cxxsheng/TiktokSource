package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.079d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18574079d {
    public final int LIZ;
    public final int LIZIZ;
    public final List<Long> LIZJ = new ArrayList();

    public final boolean LIZ() {
        if (((ArrayList) this.LIZJ).isEmpty()) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator it = ((ArrayList) this.LIZJ).iterator();
        while (it.hasNext()) {
            if (jCurrentTimeMillis - ((Number) it.next()).longValue() > this.LIZ * 1000) {
                it.remove();
            }
        }
        if (((ArrayList) this.LIZJ).size() < this.LIZIZ) {
            return false;
        }
        return true;
    }

    public C18574079d(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
