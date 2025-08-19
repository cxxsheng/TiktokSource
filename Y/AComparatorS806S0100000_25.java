package Y;

import X.C1845040y0J;
import X.C2306761FAx;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class AComparatorS806S0100000_25 implements Comparator {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ int compare$2(AComparatorS806S0100000_25 aComparatorS806S0100000_25, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS806S0100000_25.l0).invoke(obj, obj2)).intValue();
    }

    @Override // java.util.Comparator
    public final int compare(T t2, T t3) {
        switch (this.$t) {
            case 0:
                return compare$0(this, t2, t3);
            case 1:
                return compare$1(this, t2, t3);
            case 2:
                return compare$2(this, t2, t3);
            default:
                return 0;
        }
    }

    public AComparatorS806S0100000_25(Function2 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public AComparatorS806S0100000_25(AComparatorS78S0000000_25 aComparatorS78S0000000_25, int i) {
        this.$t = i;
        this.l0 = aComparatorS78S0000000_25;
    }

    public static final int compare$0(AComparatorS806S0100000_25 aComparatorS806S0100000_25, Object obj, Object obj2) {
        int iCompare = ((Comparator) aComparatorS806S0100000_25.l0).compare(obj, obj2);
        if (iCompare == 0) {
            return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((C2306761FAx) obj2).LJI), Long.valueOf(((C2306761FAx) obj).LJI));
        }
        return iCompare;
    }

    public static final int compare$1(AComparatorS806S0100000_25 aComparatorS806S0100000_25, Object obj, Object obj2) {
        int iCompare = ((Comparator) aComparatorS806S0100000_25.l0).compare(obj, obj2);
        if (iCompare == 0) {
            return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((C1845040y0J) obj2).LIZIZ()), Long.valueOf(((C1845040y0J) obj).LIZIZ()));
        }
        return iCompare;
    }
}
