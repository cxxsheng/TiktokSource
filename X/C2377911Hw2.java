package X;

import java.util.Arrays;

/* renamed from: X.1Hw2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2377911Hw2 {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final String[] LIZJ;
    public final String[] LIZLLL;
    public final String[] LJ;
    public final String[] LJFF;
    public final String[] LJI;
    public final String[] LJII;
    public final String[] LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2377911Hw2.class != obj.getClass()) {
            return false;
        }
        C2377911Hw2 c2377911Hw2 = (C2377911Hw2) obj;
        if (this.LIZ == c2377911Hw2.LIZ && this.LIZIZ == c2377911Hw2.LIZIZ && Arrays.equals(this.LIZJ, c2377911Hw2.LIZJ) && Arrays.equals(this.LIZLLL, c2377911Hw2.LIZLLL) && Arrays.equals(this.LJ, c2377911Hw2.LJ) && Arrays.equals(this.LJFF, c2377911Hw2.LJFF) && Arrays.equals(this.LJI, c2377911Hw2.LJI) && Arrays.equals(this.LJII, c2377911Hw2.LJII) && Arrays.equals(this.LJIIIIZZ, c2377911Hw2.LJIIIIZZ)) {
            return true;
        }
        return false;
    }

    public C2377911Hw2(boolean z, boolean z2, String[] strArr, String[] strArr2, String[] strArr3, String[] strArr4, String[] strArr5, String[] strArr6, String[] strArr7) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = strArr;
        this.LIZLLL = strArr2;
        this.LJ = strArr3;
        this.LJFF = strArr4;
        this.LJI = strArr5;
        this.LJII = strArr6;
        this.LJIIIIZZ = strArr7;
    }
}
