package Y;

import java.util.Comparator;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class AComparatorS809S0100000_28 implements Comparator {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ int compare$0(AComparatorS809S0100000_28 aComparatorS809S0100000_28, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS809S0100000_28.l0).invoke(obj, obj2)).intValue();
    }

    public static final /* synthetic */ int compare$1(AComparatorS809S0100000_28 aComparatorS809S0100000_28, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS809S0100000_28.l0).invoke(obj, obj2)).intValue();
    }

    public static final /* synthetic */ int compare$2(AComparatorS809S0100000_28 aComparatorS809S0100000_28, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS809S0100000_28.l0).invoke(obj, obj2)).intValue();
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
            default:
                return 0;
        }
    }

    public AComparatorS809S0100000_28(Function2 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }
}
