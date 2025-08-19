package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Hpf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public abstract class AbstractC2373961Hpf extends AbstractC2374561Hqd {
    public final AbstractC2372801Hnn c;

    @Override // X.AbstractC2374541Hqb
    public final int LIZLLL() {
        return 8;
    }

    public abstract int LJIIIIZZ(C2373841HpT c2373841HpT);

    public abstract String LJIIIZ();

    public AbstractC2373961Hpf(AbstractC2372801Hnn abstractC2372801Hnn) {
        super(abstractC2372801Hnn.a);
        this.c = abstractC2372801Hnn;
    }

    @Override // X.AbstractC2374541Hqb
    public void LIZIZ(C2373841HpT c2373841HpT) {
        c2373841HpT.LJI.LJIILIIL(this.b);
        c2373841HpT.LJFF.LJIIL(this.c.b.a);
    }

    @Override // X.AbstractC2374541Hqb
    public final void LJ(C2373841HpT c2373841HpT, C2373391Hok c2373391Hok) {
        C2373871HpW c2373871HpW = c2373841HpT.LJI;
        C2373951Hpe c2373951Hpe = c2373841HpT.LJFF;
        C2372811Hno c2372811Hno = this.c.b;
        int iLJIIJJI = c2373871HpW.LJIIJJI(this.b);
        int iLJIIJJI2 = c2373951Hpe.LJIIJJI(c2372811Hno.a);
        int iLJIIIIZZ = LJIIIIZZ(c2373841HpT);
        if (c2373391Hok.LIZLLL()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LJI());
            sb.append(' ');
            sb.append(this.c.toHuman());
            c2373391Hok.LIZIZ(0, StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("  class_idx: ");
            sb2.append(C2374501HqX.LIZJ(iLJIIJJI));
            c2373391Hok.LIZIZ(2, StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(LJIIIZ());
            sb3.append(':');
            c2373391Hok.LIZIZ(2, String.format("  %-10s %s", StringBuilderCache.release(sb3), C2374501HqX.LIZJ(iLJIIIIZZ)));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("  name_idx:  ");
            sb4.append(C2374501HqX.LJ(iLJIIJJI2));
            c2373391Hok.LIZIZ(4, StringBuilderCache.release(sb4));
        }
        c2373391Hok.LJIIJJI(iLJIIJJI);
        c2373391Hok.LJIIJJI(iLJIIIIZZ);
        c2373391Hok.LJIIJ(iLJIIJJI2);
    }
}
