package Y;

import java.util.Comparator;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class AComparatorS796S0100000_12 implements Comparator {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ int compare$0(AComparatorS796S0100000_12 aComparatorS796S0100000_12, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS796S0100000_12.l0).invoke(obj, obj2)).intValue();
    }

    public static final /* synthetic */ int compare$1(AComparatorS796S0100000_12 aComparatorS796S0100000_12, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS796S0100000_12.l0).invoke(obj, obj2)).intValue();
    }

    public static final /* synthetic */ int compare$2(AComparatorS796S0100000_12 aComparatorS796S0100000_12, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS796S0100000_12.l0).invoke(obj, obj2)).intValue();
    }

    public static final /* synthetic */ int compare$3(AComparatorS796S0100000_12 aComparatorS796S0100000_12, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS796S0100000_12.l0).invoke(obj, obj2)).intValue();
    }

    public static final /* synthetic */ int compare$4(AComparatorS796S0100000_12 aComparatorS796S0100000_12, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS796S0100000_12.l0).invoke(obj, obj2)).intValue();
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return compare$0(this, obj, obj2);
            case 1:
                return compare$1(this, obj, obj2);
            case 2:
                return compare$2(this, obj, obj2);
            case 3:
                return compare$3(this, obj, obj2);
            case 4:
                return compare$4(this, obj, obj2);
            default:
                return 0;
        }
    }

    public AComparatorS796S0100000_12(Function2 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }
}
