package X;

import com.android.dex.DexException;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;

/* renamed from: X.1HoP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2373181HoP {
    public final C2373751HpK LIZ;
    public final int LIZIZ;
    public ArrayList<AbstractC2373351Hog> LIZJ;
    public int LJFF;
    public final int LJI;
    public int LJ = -1;
    public boolean LIZLLL = false;

    public final void LIZJ() {
        int size = this.LIZJ.size();
        for (int i = 0; i < size; i++) {
            AbstractC2373351Hog abstractC2373351Hog = this.LIZJ.get(i);
            if (!(abstractC2373351Hog instanceof C2373071HoE)) {
                this.LIZJ.set(i, abstractC2373351Hog.LJIIJ(1));
            }
        }
        this.LJ++;
    }

    public final void LIZIZ() {
        int size = this.LIZJ.size();
        int i = this.LIZIZ + this.LJ + this.LJFF;
        int i2 = i - this.LJI;
        C2372981Ho5 c2372981Ho5 = new C2372981Ho5(i);
        for (int i3 = 0; i3 < i; i3++) {
            if (i3 >= i2) {
                c2372981Ho5.LIZ(i3, i3 + 1);
            } else {
                c2372981Ho5.LIZ(i3, i3);
            }
        }
        for (int i4 = 0; i4 < size; i4++) {
            AbstractC2373351Hog abstractC2373351Hog = this.LIZJ.get(i4);
            if (!(abstractC2373351Hog instanceof C2373071HoE)) {
                this.LIZJ.set(i4, abstractC2373351Hog.LJIIIIZZ(c2372981Ho5));
            }
        }
        this.LJFF++;
    }

    public final void LIZ(AbstractC2373351Hog abstractC2373351Hog) {
        this.LIZJ.add(abstractC2373351Hog);
        if (!this.LIZLLL && abstractC2373351Hog.LIZJ.LIZJ >= 0) {
            this.LIZLLL = true;
        }
        if (abstractC2373351Hog instanceof C2372941Ho1) {
            C2372931Ho0 c2372931Ho0 = ((C2372941Ho1) abstractC2373351Hog).LJ;
            int iLJFF = c2372931Ho0.LJFF();
            for (int i = 0; i < iLJFF; i++) {
                if (c2372931Ho0.LIZLLL(i) != null) {
                    throw null;
                }
            }
            return;
        }
        if ((abstractC2373351Hog instanceof C2372951Ho2) && ((C2372951Ho2) abstractC2373351Hog).LJ != null) {
            throw null;
        }
    }

    public final C2373421Hon LIZLLL(AbstractC2373351Hog abstractC2373351Hog) {
        C2373421Hon c2373421HonLJ = LJ(abstractC2373351Hog.LJIIJJI(abstractC2373351Hog.LIZLLL.LJIIIZ(abstractC2373351Hog.LIZIZ.LJ, null)), abstractC2373351Hog.LIZIZ);
        if (c2373421HonLJ != null) {
            return c2373421HonLJ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No expanded opcode for ");
        sb.append(abstractC2373351Hog);
        throw new DexException(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.1Hol] */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v2, types: [int] */
    /* JADX WARN: Type inference failed for: r4v3, types: [int] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.BitSet] */
    public final boolean LJFF(C2373421Hon[] c2373421HonArr) {
        int iLIZJ;
        int iLIZJ2;
        int i = this.LJ;
        if (i < 0) {
            i = 0;
        }
        boolean z = false;
        while (true) {
            int size = this.LIZJ.size();
            int i2 = this.LJ;
            for (int i3 = 0; i3 < size; i3++) {
                AbstractC2373351Hog abstractC2373351Hog = this.LIZJ.get(i3);
                C2373421Hon c2373421Hon = c2373421HonArr[i3];
                C2373421Hon c2373421HonLJ = LJ(abstractC2373351Hog, c2373421Hon);
                if (c2373421HonLJ == null) {
                    ?? LJI = LIZLLL(abstractC2373351Hog).LIZLLL.LJI(abstractC2373351Hog);
                    ?? r4 = abstractC2373351Hog.LIZIZ.LJ;
                    int length = abstractC2373351Hog.LIZLLL.b.length;
                    if (r4 != 0 && !LJI.get(0)) {
                        iLIZJ = abstractC2373351Hog.LIZLLL.LJI(0).LIZJ();
                        iLIZJ2 = 0;
                    } else {
                        iLIZJ = 0;
                        iLIZJ2 = 0;
                    }
                    while (r4 < length) {
                        if (!LJI.get(r4)) {
                            iLIZJ2 += abstractC2373351Hog.LIZLLL.LJI(r4).LIZJ();
                        }
                        r4++;
                    }
                    int iMax = Math.max(iLIZJ2, iLIZJ);
                    if (iMax > i2) {
                        i2 = iMax;
                    }
                } else {
                    if (c2373421Hon == c2373421HonLJ) {
                    }
                }
                c2373421HonArr[i3] = c2373421HonLJ;
            }
            if (i >= i2) {
                this.LJ = i;
                return z;
            }
            int i4 = i2 - i;
            int size2 = this.LIZJ.size();
            for (int i5 = 0; i5 < size2; i5++) {
                AbstractC2373351Hog abstractC2373351Hog2 = this.LIZJ.get(i5);
                if (!(abstractC2373351Hog2 instanceof C2373071HoE)) {
                    this.LIZJ.set(i5, abstractC2373351Hog2.LJIIJ(i4));
                }
            }
            z = true;
            i = i2;
        }
    }

    public final C2373421Hon LJ(AbstractC2373351Hog abstractC2373351Hog, C2373421Hon c2373421Hon) {
        if (c2373421Hon != null) {
            while (!c2373421Hon.LIZLLL.LJIIIZ(abstractC2373351Hog)) {
                int i = c2373421Hon.LIZJ;
                if (i == -1) {
                    return null;
                }
                try {
                    c2373421Hon = C2374431HqQ.LIZ[i + 1];
                } catch (ArrayIndexOutOfBoundsException unused) {
                }
                if (c2373421Hon == null) {
                    throw new IllegalArgumentException("bogus opcode");
                }
            }
            this.LIZ.getClass();
        }
        return c2373421Hon;
    }

    public C2373181HoP(C2373751HpK c2373751HpK, int i, int i2, int i3) {
        this.LIZ = c2373751HpK;
        this.LIZIZ = i2;
        this.LIZJ = new ArrayList<>(i);
        this.LJI = i3;
    }
}
