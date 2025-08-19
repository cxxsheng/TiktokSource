package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Hoi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2373371Hoi extends AbstractC2373411Hom {
    public final AbstractC2372861Hnt[] LJ;
    public final int[] LJFF;
    public int LJI;

    @Override // X.AbstractC2373351Hog
    public final String LIZLLL() {
        return LIZ();
    }

    @Override // X.AbstractC2373351Hog
    public final String LIZ() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < this.LJ.length; i++) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(this.LJ[i].toHuman());
        }
        return sb.toString();
    }

    @Override // X.AbstractC2373351Hog
    public final String LIZJ() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < this.LJ.length; i++) {
            if (this.LJFF[i] != -1) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(this.LJ[i].LJ());
                sb.append('@');
                int iLJIILIIL = LJIILIIL(i);
                if (iLJIILIIL < 65536) {
                    sb.append(C2374501HqX.LIZJ(iLJIILIIL));
                } else {
                    sb.append(C2374501HqX.LJ(iLJIILIIL));
                }
            } else {
                return "";
            }
        }
        return sb.toString();
    }

    @Override // X.AbstractC2373351Hog
    public final AbstractC2373351Hog LJIIIZ(C2373421Hon c2373421Hon) {
        return new C2373371Hoi(c2373421Hon, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI);
    }

    @Override // X.AbstractC2373351Hog
    public final AbstractC2373351Hog LJIIJJI(C2373401Hol c2373401Hol) {
        return new C2373371Hoi(this.LIZIZ, this.LIZJ, c2373401Hol, this.LJ, this.LJFF, this.LJI);
    }

    public final int LJIILIIL(int i) {
        int i2 = this.LJFF[i];
        if (i2 != -1) {
            return i2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("index not yet set for constant ");
        sb.append(i);
        sb.append(" value = ");
        sb.append(this.LJ[i]);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public C2373371Hoi(C2373421Hon c2373421Hon, C2373121HoJ c2373121HoJ, C2373401Hol c2373401Hol, AbstractC2372861Hnt[] abstractC2372861HntArr, int[] iArr, int i) {
        super(c2373421Hon, c2373121HoJ, c2373401Hol);
        this.LJ = abstractC2372861HntArr;
        this.LJFF = iArr;
        this.LJI = i;
    }
}
