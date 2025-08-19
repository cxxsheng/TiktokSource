package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Ho1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2372941Ho1 extends AbstractC2373271HoY {
    public final C2372931Ho0 LJ;

    @Override // X.AbstractC2373351Hog
    public final String LIZ() {
        return this.LJ.toString();
    }

    @Override // X.AbstractC2373351Hog
    public final String LJI() {
        int iLJFF = this.LJ.LJFF();
        int length = this.LJ.b.length;
        StringBuilder sb = new StringBuilder((iLJFF * 40) + 100);
        sb.append("local-snapshot");
        for (int i = 0; i < length; i++) {
            C2372881Hnv c2372881HnvLIZLLL = this.LJ.LIZLLL(i);
            if (c2372881HnvLIZLLL != null) {
                sb.append("\n  ");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(c2372881HnvLIZLLL.LJFF());
                sb2.append(' ');
                throw null;
            }
        }
        return sb.toString();
    }

    @Override // X.AbstractC2373351Hog
    public final AbstractC2373351Hog LJIIJJI(C2373401Hol c2373401Hol) {
        return new C2372941Ho1(this.LIZJ, this.LJ);
    }

    @Override // X.AbstractC2373351Hog
    public final AbstractC2373351Hog LJIIIIZZ(C2372981Ho5 c2372981Ho5) {
        C2373121HoJ c2373121HoJ = this.LIZJ;
        C2372931Ho0 c2372931Ho0 = this.LJ;
        int length = c2372931Ho0.b.length;
        C2372931Ho0 c2372931Ho02 = new C2372931Ho0(c2372981Ho5.LIZIZ);
        for (int i = 0; i < length; i++) {
            C2372881Hnv c2372881HnvLIZLLL = c2372931Ho0.LIZLLL(i);
            if (c2372881HnvLIZLLL != null) {
                c2372931Ho02.LJ(c2372981Ho5.LIZIZ(c2372881HnvLIZLLL));
            }
        }
        c2372931Ho02.a = false;
        if (!c2372931Ho02.equals(c2372931Ho0)) {
            c2372931Ho0 = c2372931Ho02;
        }
        return new C2372941Ho1(c2373121HoJ, c2372931Ho0);
    }

    @Override // X.AbstractC2373271HoY, X.AbstractC2373351Hog
    public final AbstractC2373351Hog LJIIJ(int i) {
        C2373121HoJ c2373121HoJ = this.LIZJ;
        C2372931Ho0 c2372931Ho0 = this.LJ;
        int length = c2372931Ho0.b.length;
        C2372931Ho0 c2372931Ho02 = new C2372931Ho0(length + i);
        for (int i2 = 0; i2 < length; i2++) {
            C2372881Hnv c2372881HnvLJII = c2372931Ho0.b[i2];
            if (c2372881HnvLJII != null) {
                if (i != 0) {
                    c2372881HnvLJII = c2372881HnvLJII.LJII(c2372881HnvLJII.a + i);
                }
                c2372931Ho02.LJ(c2372881HnvLJII);
            }
        }
        c2372931Ho02.c = c2372931Ho0.c;
        if (!c2372931Ho0.a) {
            c2372931Ho02.a = false;
        }
        return new C2372941Ho1(c2373121HoJ, c2372931Ho02);
    }

    public C2372941Ho1(C2373121HoJ c2373121HoJ, C2372931Ho0 c2372931Ho0) {
        super(c2373121HoJ);
        if (c2372931Ho0 != null) {
            this.LJ = c2372931Ho0;
            return;
        }
        throw new NullPointerException("locals == null");
    }
}
