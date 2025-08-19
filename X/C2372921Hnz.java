package X;

import com.android.dx.dex.code.LocalList;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: X.1Hnz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2372921Hnz {
    public final ArrayList<C2371521Hlj> LIZ;
    public int LIZIZ = 0;
    public C2372931Ho0 LIZJ = null;
    public int[] LIZLLL = null;

    public C2372921Hnz(int i) {
        this.LIZ = new ArrayList<>(i);
    }

    public static C2372881Hnv LIZLLL(C2372881Hnv c2372881Hnv) {
        if (c2372881Hnv != null && c2372881Hnv.getType() == C2372761Hnj.p) {
            return C2372881Hnv.LIZLLL(c2372881Hnv.a, C2372761Hnj.v);
        }
        return c2372881Hnv;
    }

    public final void LIZ(int i, int i2) {
        boolean z;
        int[] iArr = this.LIZLLL;
        if (iArr == null) {
            z = true;
        } else {
            z = false;
        }
        if (i == 0) {
            if (!z) {
                return;
            }
        } else if (i >= 0) {
            if (!z && i2 < iArr.length) {
                return;
            }
        } else {
            throw new RuntimeException("shouldn't happen");
        }
        int i3 = i2 + 1;
        C2372931Ho0 c2372931Ho0 = new C2372931Ho0(i3);
        int[] iArr2 = new int[i3];
        Arrays.fill(iArr2, -1);
        if (!z) {
            C2372931Ho0 c2372931Ho02 = this.LIZJ;
            int length = c2372931Ho02.b.length;
            for (int i4 = 0; i4 < length; i4++) {
                C2372881Hnv c2372881HnvLIZLLL = c2372931Ho02.LIZLLL(i4);
                if (c2372881HnvLIZLLL != null) {
                    c2372931Ho0.LJ(c2372881HnvLIZLLL);
                }
            }
            int[] iArr3 = this.LIZLLL;
            System.arraycopy(iArr3, 0, iArr2, 0, iArr3.length);
        }
        this.LIZJ = c2372931Ho0;
        this.LIZLLL = iArr2;
    }

    public final void LJ(int i, C2372881Hnv c2372881Hnv) {
        C2372881Hnv c2372881HnvLIZLLL;
        C2372881Hnv c2372881HnvLIZLLL2;
        int i2 = c2372881Hnv.a;
        C2372881Hnv c2372881HnvLIZLLL3 = LIZLLL(c2372881Hnv);
        LIZ(i, i2);
        C2372881Hnv c2372881HnvLIZLLL4 = this.LIZJ.LIZLLL(i2);
        int i3 = 0;
        if (c2372881HnvLIZLLL4 != null && c2372881HnvLIZLLL3.b.getType().equals(c2372881HnvLIZLLL4.b.getType())) {
            if (c2372881HnvLIZLLL3.a == c2372881HnvLIZLLL4.a) {
                return;
            }
        } else {
            c2372881HnvLIZLLL3.getClass();
        }
        C2372931Ho0 c2372931Ho0 = this.LIZJ;
        int length = c2372931Ho0.b.length;
        while (true) {
            if (i3 < length) {
                C2372881Hnv c2372881Hnv2 = c2372931Ho0.b[i3];
                if (c2372881Hnv2 != null && c2372881HnvLIZLLL3.b.getType().equals(c2372881Hnv2.b.getType())) {
                    LIZIZ(i, LocalList.Disposition.END_MOVED, c2372881Hnv2);
                    break;
                }
                i3++;
            } else {
                break;
            }
        }
        int i4 = this.LIZLLL[i2];
        if (c2372881HnvLIZLLL4 == null) {
            if (i4 >= 0) {
                this.LIZ.get(i4).getClass();
                if (i == 0) {
                    throw null;
                }
            }
            if (i2 > 0 && (c2372881HnvLIZLLL2 = this.LIZJ.LIZLLL(i2 - 1)) != null && c2372881HnvLIZLLL2.LJ()) {
                LIZIZ(i, LocalList.Disposition.END_CLOBBERED_BY_NEXT, c2372881HnvLIZLLL2);
            }
            if (c2372881HnvLIZLLL3.LJ() && (c2372881HnvLIZLLL = this.LIZJ.LIZLLL(i2 + 1)) != null) {
                LIZIZ(i, LocalList.Disposition.END_CLOBBERED_BY_PREV, c2372881HnvLIZLLL);
            }
            new C2371521Hlj(i, LocalList.Disposition.START, c2372881HnvLIZLLL3);
            throw null;
        }
        new C2371521Hlj(i, LocalList.Disposition.END_REPLACED, c2372881HnvLIZLLL4);
        throw null;
    }

    public final void LIZIZ(int i, LocalList.Disposition disposition, C2372881Hnv c2372881Hnv) {
        if (disposition != LocalList.Disposition.START) {
            int i2 = this.LIZLLL[c2372881Hnv.a];
            if (i2 >= 0) {
                this.LIZ.get(i2).getClass();
                if (i == 0) {
                    throw null;
                }
            }
            LIZJ(i, disposition, c2372881Hnv);
            return;
        }
        throw new RuntimeException("shouldn't happen");
    }

    public final void LIZJ(int i, LocalList.Disposition disposition, C2372881Hnv c2372881Hnv) {
        int i2 = c2372881Hnv.a;
        C2372881Hnv c2372881HnvLIZLLL = LIZLLL(c2372881Hnv);
        LIZ(i, i2);
        if (this.LIZLLL[i2] >= 0) {
            return;
        }
        int size = this.LIZ.size() - 1;
        while (size >= 0) {
            if (this.LIZ.get(size) == null) {
                size--;
            } else {
                if (i != 0) {
                    new C2371521Hlj(i, disposition, c2372881HnvLIZLLL);
                    throw null;
                }
                throw null;
            }
        }
        C2372931Ho0 c2372931Ho0 = this.LIZJ;
        c2372931Ho0.getClass();
        try {
            c2372931Ho0.b[c2372881HnvLIZLLL.a] = null;
            c2372931Ho0.c = -1;
            this.LIZ.set(size, null);
            this.LIZIZ++;
            do {
                size--;
                if (size < 0) {
                    return;
                }
            } while (this.LIZ.get(size) == null);
            throw null;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new IllegalArgumentException("bogus reg");
        }
    }
}
