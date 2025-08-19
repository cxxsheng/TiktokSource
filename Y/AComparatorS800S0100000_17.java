package Y;

import java.util.Comparator;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class AComparatorS800S0100000_17 implements Comparator {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ int compare$0(AComparatorS800S0100000_17 aComparatorS800S0100000_17, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS800S0100000_17.l0).invoke(obj, obj2)).intValue();
    }

    public static final /* synthetic */ int compare$1(AComparatorS800S0100000_17 aComparatorS800S0100000_17, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS800S0100000_17.l0).invoke(obj, obj2)).intValue();
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return compare$0(this, obj, obj2);
            case 1:
                return compare$1(this, obj, obj2);
            default:
                return 0;
        }
    }

    public AComparatorS800S0100000_17(Function2 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }
}
