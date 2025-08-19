package Y;

import X.AbstractC915910Zpi;
import X.AbstractC924270a3C;
import X.C16O1;
import com.bytedance.android.live.strategy.api.CombineInfo;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import java.util.Comparator;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public class AComparatorS75S0000000_22 implements Comparator {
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
            case 3:
                return compare$3(this, t2, t3);
            case 4:
                return compare$4(this, t2, t3);
            default:
                return 0;
        }
    }

    public AComparatorS75S0000000_22(int i) {
        this.$t = i;
    }

    public static final int compare$0(AComparatorS75S0000000_22 aComparatorS75S0000000_22, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((CombineInfo) obj2).getPriority(), ((CombineInfo) obj).getPriority());
    }

    public static final int compare$2(AComparatorS75S0000000_22 aComparatorS75S0000000_22, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(-((AbstractC915910Zpi) obj).getType()), Integer.valueOf(-((AbstractC915910Zpi) obj2).getType()));
    }

    public static final int compare$3(AComparatorS75S0000000_22 aComparatorS75S0000000_22, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(-((AbstractC924270a3C) obj).LIZJ()), Integer.valueOf(-((AbstractC924270a3C) obj2).LIZJ()));
    }

    public static final int compare$4(AComparatorS75S0000000_22 aComparatorS75S0000000_22, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((HotSearchItem) obj2).getEventTime(), ((HotSearchItem) obj).getEventTime());
    }

    public static final int compare$1(AComparatorS75S0000000_22 aComparatorS75S0000000_22, Object obj, Object obj2) {
        long j;
        C16O1 c16o1;
        Object value = ((Map.Entry) obj).getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
        ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) value;
        C16O1 c16o12 = null;
        if (concurrentLinkedQueue.size() > 0) {
            c16o12 = (C16O1) CollectionsKt___CollectionsKt.last(concurrentLinkedQueue);
        }
        long j2 = 0;
        if (c16o12 != null) {
            j = c16o12.LIZJ;
        } else {
            j = 0;
        }
        Long lValueOf = Long.valueOf(j);
        Object value2 = ((Map.Entry) obj2).getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "<get-value>(...)");
        ConcurrentLinkedQueue concurrentLinkedQueue2 = (ConcurrentLinkedQueue) value2;
        if (concurrentLinkedQueue2.size() > 0 && (c16o1 = (C16O1) CollectionsKt___CollectionsKt.last(concurrentLinkedQueue2)) != null) {
            j2 = c16o1.LIZJ;
        }
        return ComparisonsKt__ComparisonsKt.compareValues(lValueOf, Long.valueOf(j2));
    }
}
