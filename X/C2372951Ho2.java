package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Ho2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2372951Ho2 extends AbstractC2373271HoY {
    public final C2372881Hnv LJ;

    @Override // X.AbstractC2373351Hog
    public final String LIZ() {
        return this.LJ.LJI(false);
    }

    @Override // X.AbstractC2373351Hog
    public final String LJI() {
        StringBuilderCache.get().append("local-start ");
        C2372881Hnv c2372881Hnv = this.LJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c2372881Hnv.LJFF());
        sb.append(' ');
        throw null;
    }

    @Override // X.AbstractC2373351Hog
    public final AbstractC2373351Hog LJIIIIZZ(C2372981Ho5 c2372981Ho5) {
        return new C2372951Ho2(this.LIZJ, c2372981Ho5.LIZIZ(this.LJ));
    }

    @Override // X.AbstractC2373351Hog
    public final AbstractC2373351Hog LJIIJJI(C2373401Hol c2373401Hol) {
        return new C2372951Ho2(this.LIZJ, this.LJ);
    }

    @Override // X.AbstractC2373271HoY, X.AbstractC2373351Hog
    public final AbstractC2373351Hog LJIIJ(int i) {
        C2373121HoJ c2373121HoJ = this.LIZJ;
        C2372881Hnv c2372881HnvLJII = this.LJ;
        if (i == 0) {
            c2372881HnvLJII.getClass();
        } else {
            c2372881HnvLJII = c2372881HnvLJII.LJII(c2372881HnvLJII.a + i);
        }
        return new C2372951Ho2(c2373121HoJ, c2372881HnvLJII);
    }

    public C2372951Ho2(C2373121HoJ c2373121HoJ, C2372881Hnv c2372881Hnv) {
        super(c2373121HoJ);
        if (c2372881Hnv != null) {
            this.LJ = c2372881Hnv;
            return;
        }
        throw new NullPointerException("local == null");
    }
}
