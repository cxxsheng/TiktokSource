package Y;

import X.C11UI;
import X.C11UM;
import X.C11UN;
import X.C11UR;
import X.C11XA;
import X.C11YR;
import java.util.Comparator;

/* loaded from: classes35.dex */
public class AComparatorS104S0101000_39 implements Comparator {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return compare$0(this, obj, obj2);
            case 1:
                return compare$1(this, obj, obj2);
            default:
                return 0;
        }
    }

    public AComparatorS104S0101000_39(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }

    public static final int compare$0(AComparatorS104S0101000_39 aComparatorS104S0101000_39, Object obj, Object obj2) {
        C11XA c11xa = (C11XA) obj;
        C11XA c11xa2 = (C11XA) obj2;
        int i = aComparatorS104S0101000_39.i1;
        if (i != 1) {
            if (i != 4) {
                return 0;
            }
            C11YR c11yr = (C11YR) aComparatorS104S0101000_39.l0;
            long j = c11xa.LIZ.LJJJ;
            long j2 = c11xa2.LIZ.LJJJ;
            c11yr.getClass();
            long j3 = j - j2;
            if (j3 >= 0) {
                if (j3 > 0) {
                    return -1;
                }
                return 0;
            }
            return 1;
        }
        C11YR c11yr2 = (C11YR) aComparatorS104S0101000_39.l0;
        long j4 = c11xa.LIZ.LJJIZ;
        long j5 = c11xa2.LIZ.LJJIZ;
        c11yr2.getClass();
        long j6 = j4 - j5;
        if (j6 >= 0) {
            if (j6 > 0) {
                return -1;
            }
            return 0;
        }
        return 1;
    }

    public static final int compare$1(AComparatorS104S0101000_39 aComparatorS104S0101000_39, Object obj, Object obj2) {
        C11UR c11ur = (C11UR) aComparatorS104S0101000_39.l0;
        int i = aComparatorS104S0101000_39.i1;
        C11UN c11un = (C11UN) obj2;
        c11ur.getClass();
        C11UM c11um = ((C11UN) obj).LIZIZ;
        if (!(c11um instanceof C11UI)) {
            return 0;
        }
        C11UM c11um2 = c11un.LIZIZ;
        if (!(c11um2 instanceof C11UI)) {
            return 0;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return 0;
                }
                long j = ((C11UI) c11um).LJJIL - ((C11UI) c11um2).LJJIL;
                if (j >= 0) {
                    if (j <= 0) {
                        return 0;
                    }
                } else {
                    return 1;
                }
            } else {
                long j2 = ((C11UI) c11um).LJJJ - ((C11UI) c11um2).LJJJ;
                if (j2 >= 0) {
                    if (j2 <= 0) {
                        return 0;
                    }
                } else {
                    return 1;
                }
            }
        } else {
            long j3 = ((C11UI) c11um).LJJIZ - ((C11UI) c11um2).LJJIZ;
            if (j3 >= 0) {
                if (j3 <= 0) {
                    return 0;
                }
            } else {
                return 1;
            }
        }
        return -1;
    }
}
