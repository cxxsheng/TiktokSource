package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Hoh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2373361Hoh extends AbstractC2373411Hom {
    public final AbstractC2372861Hnt LJ;
    public int LJFF;
    public int LJI;

    @Override // X.AbstractC2373351Hog
    public final String LIZ() {
        return this.LJ.toHuman();
    }

    @Override // X.AbstractC2373351Hog
    public final String LIZLLL() {
        AbstractC2372861Hnt abstractC2372861Hnt = this.LJ;
        if (abstractC2372861Hnt instanceof C2372681Hnb) {
            return ((C2372681Hnb) abstractC2372861Hnt).LJFF();
        }
        return abstractC2372861Hnt.toHuman();
    }

    public final int LJIILIIL() {
        int i = this.LJFF;
        if (i >= 0) {
            return i;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("index not yet set for ");
        sb.append(this.LJ);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    @Override // X.AbstractC2373351Hog
    public final String LIZJ() {
        if (this.LJFF >= 0) {
            StringBuilder sb = new StringBuilder(20);
            sb.append(this.LJ.LJ());
            sb.append('@');
            int i = this.LJFF;
            if (i < 65536) {
                sb.append(C2374501HqX.LIZJ(i));
            } else {
                sb.append(C2374501HqX.LJ(i));
            }
            return sb.toString();
        }
        return "";
    }

    @Override // X.AbstractC2373351Hog
    public final AbstractC2373351Hog LJIIIZ(C2373421Hon c2373421Hon) {
        C2373361Hoh c2373361Hoh = new C2373361Hoh(c2373421Hon, this.LIZJ, this.LIZLLL, this.LJ);
        int i = this.LJFF;
        if (i >= 0) {
            c2373361Hoh.LJIILL(i);
        }
        int i2 = this.LJI;
        if (i2 >= 0) {
            c2373361Hoh.LJIILJJIL(i2);
        }
        return c2373361Hoh;
    }

    @Override // X.AbstractC2373351Hog
    public final AbstractC2373351Hog LJIIJJI(C2373401Hol c2373401Hol) {
        C2373361Hoh c2373361Hoh = new C2373361Hoh(this.LIZIZ, this.LIZJ, c2373401Hol, this.LJ);
        int i = this.LJFF;
        if (i >= 0) {
            c2373361Hoh.LJIILL(i);
        }
        int i2 = this.LJI;
        if (i2 >= 0) {
            c2373361Hoh.LJIILJJIL(i2);
        }
        return c2373361Hoh;
    }

    public final void LJIILJJIL(int i) {
        if (i >= 0) {
            if (this.LJI < 0) {
                this.LJI = i;
                return;
            }
            throw new IllegalStateException("class index already set");
        }
        throw new IllegalArgumentException("index < 0");
    }

    public final void LJIILL(int i) {
        if (i >= 0) {
            if (this.LJFF < 0) {
                this.LJFF = i;
                return;
            }
            throw new IllegalStateException("index already set");
        }
        throw new IllegalArgumentException("index < 0");
    }

    public C2373361Hoh(C2373421Hon c2373421Hon, C2373121HoJ c2373121HoJ, C2373401Hol c2373401Hol, AbstractC2372861Hnt abstractC2372861Hnt) {
        super(c2373421Hon, c2373121HoJ, c2373401Hol);
        if (abstractC2372861Hnt != null) {
            this.LJ = abstractC2372861Hnt;
            this.LJFF = -1;
            this.LJI = -1;
            return;
        }
        throw new NullPointerException("constant == null");
    }
}
