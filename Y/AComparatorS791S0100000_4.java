package Y;

import java.util.Comparator;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public class AComparatorS791S0100000_4 implements Comparator {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ int compare$0(AComparatorS791S0100000_4 aComparatorS791S0100000_4, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS791S0100000_4.l0).invoke(obj, obj2)).intValue();
    }

    public static final /* synthetic */ int compare$3(AComparatorS791S0100000_4 aComparatorS791S0100000_4, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS791S0100000_4.l0).invoke(obj, obj2)).intValue();
    }

    public static final /* synthetic */ int compare$4(AComparatorS791S0100000_4 aComparatorS791S0100000_4, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS791S0100000_4.l0).invoke(obj, obj2)).intValue();
    }

    public static final /* synthetic */ int compare$5(AComparatorS791S0100000_4 aComparatorS791S0100000_4, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS791S0100000_4.l0).invoke(obj, obj2)).intValue();
    }

    public static final /* synthetic */ int compare$6(AComparatorS791S0100000_4 aComparatorS791S0100000_4, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS791S0100000_4.l0).invoke(obj, obj2)).intValue();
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
            case 5:
                return compare$5(this, obj, obj2);
            case 6:
                return compare$6(this, obj, obj2);
            default:
                return 0;
        }
    }

    public AComparatorS791S0100000_4(Function2 function, int i) {
        this.$t = i;
        switch (i) {
            case 0:
            case 3:
            case 4:
            case 5:
            case 6:
                Intrinsics.checkNotNullParameter(function, "function");
                this.l0 = function;
                break;
            case 1:
            case 2:
            default:
                this.l0 = function;
                break;
        }
    }

    public static final int compare$1(AComparatorS791S0100000_4 aComparatorS791S0100000_4, Object obj, Object obj2) {
        Function2 tmp0 = (Function2) aComparatorS791S0100000_4.l0;
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        return ((Number) tmp0.invoke(obj, obj2)).intValue();
    }

    public static final int compare$2(AComparatorS791S0100000_4 aComparatorS791S0100000_4, Object obj, Object obj2) {
        Function2 tmp0 = (Function2) aComparatorS791S0100000_4.l0;
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        return ((Number) tmp0.invoke(obj, obj2)).intValue();
    }
}
