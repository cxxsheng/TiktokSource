package Y;

import X.C1265790iw2;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Objects;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public class AComparatorS808S0100000_27 implements Comparator {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ int compare$1(AComparatorS808S0100000_27 aComparatorS808S0100000_27, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS808S0100000_27.l0).invoke(obj, obj2)).intValue();
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return compare$0(this, obj, obj2);
            case 1:
                return compare$1(this, obj, obj2);
            case 2:
                return compare$2(this, obj, obj2);
            default:
                return 0;
        }
    }

    public final int LIZ$0(int[] iArr) {
        int i;
        int i2;
        int[] iArr2 = (int[]) this.l0;
        int i3 = iArr2[0];
        int i4 = iArr[0];
        if (i3 > i4) {
            i = (i3 - i4) * 2;
        } else {
            i = (i4 - i3) * 3;
        }
        int i5 = iArr2[1];
        int i6 = iArr[1];
        if (i5 > i6) {
            i2 = (i5 - i6) * 4;
        } else {
            i2 = i6 - i5;
        }
        return i + i2;
    }

    public AComparatorS808S0100000_27(Function2 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public AComparatorS808S0100000_27(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final int compare$0(AComparatorS808S0100000_27 aComparatorS808S0100000_27, Object obj, Object obj2) {
        return aComparatorS808S0100000_27.LIZ$0((int[]) obj) - aComparatorS808S0100000_27.LIZ$0((int[]) obj2);
    }

    public static final int compare$2(AComparatorS808S0100000_27 aComparatorS808S0100000_27, Object obj, Object obj2) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) aComparatorS808S0100000_27.l0;
        C1265790iw2 c1265790iw2 = (C1265790iw2) obj;
        C1265790iw2 c1265790iw22 = (C1265790iw2) obj2;
        if (!Objects.equals(c1265790iw2.LJ, "(null)")) {
            if (Objects.equals(c1265790iw22.LJ, "(null)")) {
                return -1;
            }
            Integer num = (Integer) linkedHashMap.get(c1265790iw22.LJ);
            Integer num2 = (Integer) linkedHashMap.get(c1265790iw2.LJ);
            if (num == null) {
                if (num2 == null) {
                    return 0;
                }
                return 1;
            }
            if (num2 != null) {
                return num.intValue() - num2.intValue();
            }
            return 1;
        }
        return 1;
    }
}
