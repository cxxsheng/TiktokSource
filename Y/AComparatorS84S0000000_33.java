package Y;

import X.C1657360t7b;
import X.C1694530u5Y;
import com.ss.android.ugc.aweme.horizon.playcontrol.IPhotosPlayStrategyProvider;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* loaded from: classes28.dex */
public class AComparatorS84S0000000_33 implements Comparator {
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
            default:
                return 0;
        }
    }

    public AComparatorS84S0000000_33(int i) {
        this.$t = i;
    }

    public static final int compare$1(AComparatorS84S0000000_33 aComparatorS84S0000000_33, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((C1694530u5Y) obj).LIZ, ((C1694530u5Y) obj2).LIZ);
    }

    public static final int compare$0(AComparatorS84S0000000_33 aComparatorS84S0000000_33, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C1657360t7b) obj2).LIZJ.LIZIZ), Integer.valueOf(((C1657360t7b) obj).LIZJ.LIZIZ));
    }

    public static final int compare$2(AComparatorS84S0000000_33 aComparatorS84S0000000_33, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((IPhotosPlayStrategyProvider) obj2).getBizType().LIZIZ), Integer.valueOf(((IPhotosPlayStrategyProvider) obj).getBizType().LIZIZ));
    }
}
