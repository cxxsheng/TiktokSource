package Y;

import X.C1415470mpS;
import X.C16O2;
import X.C20604415d9;
import X.C20605015dF;
import X.C20691215r9;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.Comparator;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public class AComparatorS92S0000000_42 implements Comparator {
    public final int $t;

    public static final int compare$2(AComparatorS92S0000000_42 aComparatorS92S0000000_42, Object obj, Object obj2) {
        return C20691215r9.LIZIZ((C1415470mpS) obj, (C1415470mpS) obj2);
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

    public AComparatorS92S0000000_42(int i) {
        this.$t = i;
    }

    public static final int compare$1(AComparatorS92S0000000_42 aComparatorS92S0000000_42, Object obj, Object obj2) {
        int i;
        C20605015dF c20605015dF = (C20605015dF) obj;
        int i2 = -2;
        if (C20604415d9.LIZIZ(c20605015dF)) {
            if (c20605015dF.LIZJ instanceof IMUser) {
                i = -2;
            } else {
                i = -1;
            }
        } else {
            i = 0;
        }
        Integer numValueOf = Integer.valueOf(i);
        C20605015dF c20605015dF2 = (C20605015dF) obj2;
        if (C20604415d9.LIZIZ(c20605015dF2)) {
            if (!(c20605015dF2.LIZJ instanceof IMUser)) {
                i2 = -1;
            }
        } else {
            i2 = 0;
        }
        return ComparisonsKt__ComparisonsKt.compareValues(numValueOf, Integer.valueOf(i2));
    }

    public static final int compare$0(AComparatorS92S0000000_42 aComparatorS92S0000000_42, Object obj, Object obj2) {
        long j;
        C16O2 c16o2;
        Object value = ((Map.Entry) obj).getValue();
        Intrinsics.checkNotNullExpressionValue(value, "it.value");
        ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) value;
        C16O2 c16o22 = null;
        if (concurrentLinkedQueue.size() > 0) {
            c16o22 = (C16O2) CollectionsKt___CollectionsKt.last(concurrentLinkedQueue);
        }
        long j2 = 0;
        if (c16o22 != null) {
            j = c16o22.LIZJ;
        } else {
            j = 0;
        }
        Long lValueOf = Long.valueOf(j);
        Object value2 = ((Map.Entry) obj2).getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "it.value");
        ConcurrentLinkedQueue concurrentLinkedQueue2 = (ConcurrentLinkedQueue) value2;
        if (concurrentLinkedQueue2.size() > 0 && (c16o2 = (C16O2) CollectionsKt___CollectionsKt.last(concurrentLinkedQueue2)) != null) {
            j2 = c16o2.LIZJ;
        }
        return ComparisonsKt__ComparisonsKt.compareValues(lValueOf, Long.valueOf(j2));
    }
}
