package Y;

import X.C0N2M;
import X.C0N4E;
import X.C0NN9;
import X.C0OVR;
import X.C600390NZy;
import X.C603820NfV;
import X.InterfaceC611420Nrl;
import android.graphics.Rect;
import java.util.Comparator;
import kotlin.Pair;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* loaded from: classes7.dex */
public class AComparatorS68S0000000_14 implements Comparator {
    public final int $t;

    @Override // java.util.Comparator
    public final int compare(T t2, T t3) {
        switch (this.$t) {
            case 0:
                return compare$0(this, t2, t3);
            case 1:
                return compare$1(this, t2, t3);
            case 2:
                return compare$2(this, t2, t3);
            case 3:
                return compare$3(this, t2, t3);
            case 4:
                return compare$4(this, t2, t3);
            case 5:
                return compare$5(this, t2, t3);
            case 6:
                return compare$6(this, t2, t3);
            case 7:
                return compare$7(this, t2, t3);
            case 8:
                return compare$8(this, t2, t3);
            case 9:
                return compare$9(this, t2, t3);
            case 10:
                return compare$10(this, t2, t3);
            case 11:
                return compare$11(this, t2, t3);
            default:
                return 0;
        }
    }

    public AComparatorS68S0000000_14(int i) {
        this.$t = i;
    }

    public static final int compare$0(AComparatorS68S0000000_14 aComparatorS68S0000000_14, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues((C600390NZy) ((Pair) obj).getFirst(), (C600390NZy) ((Pair) obj2).getFirst());
    }

    public static final int compare$1(AComparatorS68S0000000_14 aComparatorS68S0000000_14, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C0OVR) obj).LIZ.getPriority()), Integer.valueOf(((C0OVR) obj2).LIZ.getPriority()));
    }

    public static final int compare$2(AComparatorS68S0000000_14 aComparatorS68S0000000_14, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C0OVR) obj).LIZ.getPriority()), Integer.valueOf(((C0OVR) obj2).LIZ.getPriority()));
    }

    public static final int compare$5(AComparatorS68S0000000_14 aComparatorS68S0000000_14, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((C603820NfV) obj).LIZJ(), ((C603820NfV) obj2).LIZJ());
    }

    public static final int compare$9(AComparatorS68S0000000_14 aComparatorS68S0000000_14, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C0N2M) obj).getPriority()), Integer.valueOf(((C0N2M) obj2).getPriority()));
    }

    public static final int compare$10(AComparatorS68S0000000_14 aComparatorS68S0000000_14, Object obj, Object obj2) {
        int i;
        Rect rectLJJLIIIIJ = ((C0NN9) obj).LJJLIIIIJ();
        int i2 = Integer.MIN_VALUE;
        if (rectLJJLIIIIJ != null) {
            i = rectLJJLIIIIJ.top;
        } else {
            i = Integer.MIN_VALUE;
        }
        Integer numValueOf = Integer.valueOf(i);
        Rect rectLJJLIIIIJ2 = ((C0NN9) obj2).LJJLIIIIJ();
        if (rectLJJLIIIIJ2 != null) {
            i2 = rectLJJLIIIIJ2.top;
        }
        return ComparisonsKt__ComparisonsKt.compareValues(numValueOf, Integer.valueOf(i2));
    }

    public static final int compare$11(AComparatorS68S0000000_14 aComparatorS68S0000000_14, Object obj, Object obj2) {
        int i;
        Rect rectLJJLIIIIJ = ((C0NN9) obj).LJJLIIIIJ();
        int i2 = Integer.MIN_VALUE;
        if (rectLJJLIIIIJ != null) {
            i = rectLJJLIIIIJ.top;
        } else {
            i = Integer.MIN_VALUE;
        }
        Integer numValueOf = Integer.valueOf(i);
        Rect rectLJJLIIIIJ2 = ((C0NN9) obj2).LJJLIIIIJ();
        if (rectLJJLIIIIJ2 != null) {
            i2 = rectLJJLIIIIJ2.top;
        }
        return ComparisonsKt__ComparisonsKt.compareValues(numValueOf, Integer.valueOf(i2));
    }

    public static final int compare$3(AComparatorS68S0000000_14 aComparatorS68S0000000_14, Object obj, Object obj2) {
        int iIntValue;
        Integer num;
        Integer num2;
        C0N4E c0n4e = (C0N4E) obj;
        int iIntValue2 = 99;
        if (c0n4e.LIZIZ != null && (num2 = c0n4e.LIZJ) != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = 99;
        }
        Integer numValueOf = Integer.valueOf(iIntValue);
        C0N4E c0n4e2 = (C0N4E) obj2;
        if (c0n4e2.LIZIZ != null && (num = c0n4e2.LIZJ) != null) {
            iIntValue2 = num.intValue();
        }
        return ComparisonsKt__ComparisonsKt.compareValues(numValueOf, Integer.valueOf(iIntValue2));
    }

    public static final int compare$4(AComparatorS68S0000000_14 aComparatorS68S0000000_14, Object obj, Object obj2) {
        int i;
        Rect rectLJJLIIIIJ = ((C0NN9) obj).LJJLIIIIJ();
        int i2 = Integer.MIN_VALUE;
        if (rectLJJLIIIIJ != null) {
            i = rectLJJLIIIIJ.top;
        } else {
            i = Integer.MIN_VALUE;
        }
        Integer numValueOf = Integer.valueOf(i);
        Rect rectLJJLIIIIJ2 = ((C0NN9) obj2).LJJLIIIIJ();
        if (rectLJJLIIIIJ2 != null) {
            i2 = rectLJJLIIIIJ2.top;
        }
        return ComparisonsKt__ComparisonsKt.compareValues(numValueOf, Integer.valueOf(i2));
    }

    public static final int compare$6(AComparatorS68S0000000_14 aComparatorS68S0000000_14, Object obj, Object obj2) {
        int i;
        Rect rectLJJLIIIIJ = ((InterfaceC611420Nrl) obj).LJJLIIIIJ();
        int i2 = Integer.MIN_VALUE;
        if (rectLJJLIIIIJ != null) {
            i = rectLJJLIIIIJ.top;
        } else {
            i = Integer.MIN_VALUE;
        }
        Integer numValueOf = Integer.valueOf(i);
        Rect rectLJJLIIIIJ2 = ((InterfaceC611420Nrl) obj2).LJJLIIIIJ();
        if (rectLJJLIIIIJ2 != null) {
            i2 = rectLJJLIIIIJ2.top;
        }
        return ComparisonsKt__ComparisonsKt.compareValues(numValueOf, Integer.valueOf(i2));
    }

    public static final int compare$7(AComparatorS68S0000000_14 aComparatorS68S0000000_14, Object obj, Object obj2) {
        int i;
        Rect rectLJJLIIIIJ = ((InterfaceC611420Nrl) obj).LJJLIIIIJ();
        int i2 = Integer.MIN_VALUE;
        if (rectLJJLIIIIJ != null) {
            i = rectLJJLIIIIJ.top;
        } else {
            i = Integer.MIN_VALUE;
        }
        Integer numValueOf = Integer.valueOf(i);
        Rect rectLJJLIIIIJ2 = ((InterfaceC611420Nrl) obj2).LJJLIIIIJ();
        if (rectLJJLIIIIJ2 != null) {
            i2 = rectLJJLIIIIJ2.top;
        }
        return ComparisonsKt__ComparisonsKt.compareValues(numValueOf, Integer.valueOf(i2));
    }

    public static final int compare$8(AComparatorS68S0000000_14 aComparatorS68S0000000_14, Object obj, Object obj2) {
        int i;
        Rect rectLJJLIIIIJ = ((InterfaceC611420Nrl) obj).LJJLIIIIJ();
        int i2 = Integer.MIN_VALUE;
        if (rectLJJLIIIIJ != null) {
            i = rectLJJLIIIIJ.top;
        } else {
            i = Integer.MIN_VALUE;
        }
        Integer numValueOf = Integer.valueOf(i);
        Rect rectLJJLIIIIJ2 = ((InterfaceC611420Nrl) obj2).LJJLIIIIJ();
        if (rectLJJLIIIIJ2 != null) {
            i2 = rectLJJLIIIIJ2.top;
        }
        return ComparisonsKt__ComparisonsKt.compareValues(numValueOf, Integer.valueOf(i2));
    }
}
