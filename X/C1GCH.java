package X;

import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.1GCH, reason: invalid class name */
/* loaded from: classes47.dex */
public final /* synthetic */ class C1GCH implements Runnable {
    public final /* synthetic */ C1GCJ a;
    public final /* synthetic */ C1GC4 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ C1GCH(C1GCJ c1gcj, C1GC4 c1gc4, boolean z) {
        this.a = c1gcj;
        this.b = c1gc4;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1GCJ c1gcj = this.a;
        C1GC4 c1gc4 = this.b;
        boolean z = this.c;
        c1gcj.getClass();
        if (!c1gc4.LJ) {
            c1gc4.LJ = true;
            if (!z) {
                Iterator it = ((CopyOnWriteArrayList) c1gcj.LIZ).iterator();
                while (it.hasNext()) {
                    if (((C1GC4) it.next()).LIZIZ == c1gc4.LIZIZ) {
                        return;
                    }
                }
            }
            ((CopyOnWriteArrayList) c1gcj.LIZ).add(c1gc4);
            Iterator it2 = ((HashSet) c1gcj.LIZIZ).iterator();
            while (it2.hasNext()) {
                C1GDP c1gdp = (C1GDP) it2.next();
                c1gdp.accept(c1gc4);
                if (c1gdp.isFinished()) {
                    it2.remove();
                }
            }
        }
    }
}
