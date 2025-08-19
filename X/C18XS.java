package X;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18XS, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18XS {
    public final C18YD LIZ;
    public final boolean LIZIZ;
    public AtomicInteger LIZJ;
    public int LIZLLL;
    public boolean LJ;

    public final void LIZ() {
        AtomicInteger atomicInteger = this.LIZJ;
        if (atomicInteger != null && atomicInteger.decrementAndGet() == 0) {
            if (this.LJ) {
                C18XQ c18xqLJI = C18XQ.LJI();
                C18YD c18yd = this.LIZ;
                boolean z = this.LIZIZ;
                c18xqLJI.getClass();
                C18XQ.LJIIIZ(c18yd, false, z);
                return;
            }
            if (this.LIZLLL == 0) {
                C18XQ c18xqLJI2 = C18XQ.LJI();
                C18YD c18yd2 = this.LIZ;
                boolean z2 = this.LIZIZ;
                c18xqLJI2.getClass();
                C18XQ.LJIIJJI(c18yd2, 0, z2);
                return;
            }
            C18XQ c18xqLJI3 = C18XQ.LJI();
            C18YD c18yd3 = this.LIZ;
            boolean z3 = this.LIZIZ;
            c18xqLJI3.getClass();
            C18XQ.LJIIIZ(c18yd3, true, z3);
        }
    }

    public final void LIZIZ(int i) {
        this.LIZLLL = i;
        this.LIZJ = new AtomicInteger(i);
        if (i != 0 && !this.LIZIZ) {
            C18XQ c18xqLJI = C18XQ.LJI();
            C18YD c18yd = this.LIZ;
            boolean z = this.LIZIZ;
            c18xqLJI.getClass();
            C18XQ.LJIIJ(c18yd, z);
        }
    }

    public C18XS(C18YD splashItem, boolean z) {
        Intrinsics.checkNotNullParameter(splashItem, "splashItem");
        this.LIZ = splashItem;
        this.LIZIZ = z;
    }
}
