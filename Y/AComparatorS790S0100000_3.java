package Y;

import X.C1661806Vx;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class AComparatorS790S0100000_3 implements Comparator {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ int compare$1(AComparatorS790S0100000_3 aComparatorS790S0100000_3, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS790S0100000_3.l0).invoke(obj, obj2)).intValue();
    }

    @Override // java.util.Comparator
    public final int compare(T t2, T t3) {
        switch (this.$t) {
            case 0:
                return compare$0(this, t2, t3);
            case 1:
                return compare$1(this, t2, t3);
            default:
                return 0;
        }
    }

    public AComparatorS790S0100000_3(C1661806Vx c1661806Vx, int i) {
        this.$t = i;
        this.l0 = c1661806Vx;
    }

    public AComparatorS790S0100000_3(Function2 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public static final int compare$0(AComparatorS790S0100000_3 aComparatorS790S0100000_3, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((C1661806Vx) aComparatorS790S0100000_3.l0).getPriorityMap().get(obj2), ((C1661806Vx) aComparatorS790S0100000_3.l0).getPriorityMap().get(obj));
    }
}
