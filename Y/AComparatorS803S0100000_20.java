package Y;

import X.AbstractC858890Xfw;
import X.C858860Xft;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class AComparatorS803S0100000_20 implements Comparator {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ int compare$0(AComparatorS803S0100000_20 aComparatorS803S0100000_20, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS803S0100000_20.l0).invoke(obj, obj2)).intValue();
    }

    public static final /* synthetic */ int compare$2(AComparatorS803S0100000_20 aComparatorS803S0100000_20, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS803S0100000_20.l0).invoke(obj, obj2)).intValue();
    }

    public static final /* synthetic */ int compare$3(AComparatorS803S0100000_20 aComparatorS803S0100000_20, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS803S0100000_20.l0).invoke(obj, obj2)).intValue();
    }

    public static final /* synthetic */ int compare$4(AComparatorS803S0100000_20 aComparatorS803S0100000_20, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS803S0100000_20.l0).invoke(obj, obj2)).intValue();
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

    public AComparatorS803S0100000_20(Function2 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public AComparatorS803S0100000_20(C858860Xft c858860Xft, int i) {
        this.$t = i;
        this.l0 = c858860Xft;
    }

    public static final int compare$1(AComparatorS803S0100000_20 aComparatorS803S0100000_20, Object obj, Object obj2) {
        AbstractC858890Xfw abstractC858890Xfw = (AbstractC858890Xfw) obj;
        AbstractC858890Xfw abstractC858890Xfw2 = (AbstractC858890Xfw) obj2;
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(Math.abs(((abstractC858890Xfw.LIZIZ().top + abstractC858890Xfw.LIZIZ().bottom) / 2) - (((C858860Xft) aComparatorS803S0100000_20.l0).LJIIIIZZ / 2))), Integer.valueOf(Math.abs(((abstractC858890Xfw2.LIZIZ().top + abstractC858890Xfw2.LIZIZ().bottom) / 2) - (((C858860Xft) aComparatorS803S0100000_20.l0).LJIIIIZZ / 2))));
    }
}
