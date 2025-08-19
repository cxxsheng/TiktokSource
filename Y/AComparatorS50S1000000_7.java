package Y;

import X.C02TR;
import X.InterfaceC320060CZt;
import X.InterfaceC354600DoV;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.plato.priority.Priority;
import java.util.Comparator;
import java.util.Map;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* loaded from: classes53.dex */
public class AComparatorS50S1000000_7 implements Comparator {
    public final int $t;
    public String s0;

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

    public AComparatorS50S1000000_7(String str, int i) {
        this.$t = i;
        this.s0 = str;
    }

    public static final int compare$0(AComparatorS50S1000000_7 aComparatorS50S1000000_7, Object obj, Object obj2) {
        Map<String, Object> mapLIZIZ = ((InterfaceC354600DoV) obj2).LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aComparatorS50S1000000_7.s0);
        sb.append(".validate_priority");
        Integer num = (Integer) C02TR.LIZIZ(mapLIZIZ, StringBuilderCache.release(sb));
        Map<String, Object> mapLIZIZ2 = ((InterfaceC354600DoV) obj).LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(aComparatorS50S1000000_7.s0);
        sb2.append(".validate_priority");
        return ComparisonsKt__ComparisonsKt.compareValues(num, (Integer) C02TR.LIZIZ(mapLIZIZ2, StringBuilderCache.release(sb2)));
    }

    public static final int compare$1(AComparatorS50S1000000_7 aComparatorS50S1000000_7, Object obj, Object obj2) {
        int priority;
        int priority2;
        Integer num;
        Integer num2;
        Map<String, Integer> mapPriority = ((InterfaceC320060CZt) obj).priority();
        if (mapPriority != null && (num2 = mapPriority.get(aComparatorS50S1000000_7.s0)) != null) {
            priority = num2.intValue();
        } else {
            priority = Priority.PRIORITY_DEFAULT.getPriority();
        }
        Integer numValueOf = Integer.valueOf(priority);
        Map<String, Integer> mapPriority2 = ((InterfaceC320060CZt) obj2).priority();
        if (mapPriority2 != null && (num = mapPriority2.get(aComparatorS50S1000000_7.s0)) != null) {
            priority2 = num.intValue();
        } else {
            priority2 = Priority.PRIORITY_DEFAULT.getPriority();
        }
        return ComparisonsKt__ComparisonsKt.compareValues(numValueOf, Integer.valueOf(priority2));
    }
}
