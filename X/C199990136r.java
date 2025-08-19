package X;

import android.content.Context;
import android.os.Debug;
import android.os.SystemClock;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.136r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C199990136r extends AbstractC199988136p<C199991136s, C199989136q> {
    public final List<C199989136q> LIZJ;

    @Override // X.AbstractC199988136p
    public final String LIZ() {
        return "MemorySampler";
    }

    public C199990136r(Context context) {
        super(context, new InterfaceC199984136l() { // from class: X.136s
        });
        this.LIZJ = new ArrayList();
    }

    public final C136O LIZIZ(long j) {
        C199989136q c199989136q = new C199989136q();
        c199989136q.LIZ = j;
        c199989136q.LJIIIIZZ = SystemClock.uptimeMillis();
        c199989136q.LIZIZ = Runtime.getRuntime().totalMemory();
        long jFreeMemory = Runtime.getRuntime().freeMemory();
        c199989136q.LIZJ = jFreeMemory;
        c199989136q.LIZLLL = c199989136q.LIZIZ - jFreeMemory;
        c199989136q.LJ = Runtime.getRuntime().maxMemory();
        if (c199989136q.LIZLLL > 0) {
            c199989136q.LJFF = new BigDecimal(c199989136q.LIZLLL).divide(new BigDecimal(c199989136q.LJ), 4, 4).doubleValue();
        }
        c199989136q.LJI = Long.parseLong(Debug.getRuntimeStat("art.gc.blocking-gc-count"));
        c199989136q.LJII = Long.parseLong(Debug.getRuntimeStat("art.gc.blocking-gc-time"));
        c199989136q.LJIIIZ = SystemClock.uptimeMillis();
        ((ArrayList) this.LIZJ).add(c199989136q);
        return c199989136q;
    }
}
