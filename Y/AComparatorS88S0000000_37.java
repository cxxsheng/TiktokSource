package Y;

import X.C1893960zHD;
import X.C1899210zPg;
import X.InterfaceC1893970zHE;
import X.InterfaceRunnableC1887270z6Q;
import com.ss.android.ugc.aweme.image.FrescoDomainLRUCache;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* loaded from: classes32.dex */
public class AComparatorS88S0000000_37 implements Comparator {
    public final int $t;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return compare$0(this, obj, obj2);
            case 1:
                return compare$1(this, obj, obj2);
            case 2:
                return compare$2(this, obj, obj2);
            case 3:
                return compare$3(this, obj, obj2);
            default:
                return 0;
        }
    }

    public AComparatorS88S0000000_37(int i) {
        this.$t = i;
    }

    public static final int compare$0(AComparatorS88S0000000_37 aComparatorS88S0000000_37, Object obj, Object obj2) {
        int priority;
        Runnable runnable = (Runnable) obj;
        Runnable runnable2 = (Runnable) obj2;
        int priority2 = 1;
        if (runnable instanceof InterfaceRunnableC1887270z6Q) {
            priority = ((InterfaceRunnableC1887270z6Q) runnable).getPriority();
        } else {
            priority = 1;
        }
        if (runnable2 instanceof InterfaceRunnableC1887270z6Q) {
            priority2 = ((InterfaceRunnableC1887270z6Q) runnable2).getPriority();
        }
        return priority - priority2;
    }

    public static final int compare$2(AComparatorS88S0000000_37 aComparatorS88S0000000_37, Object obj, Object obj2) {
        long j = ((C1899210zPg) obj).LIZ;
        long j2 = ((C1899210zPg) obj2).LIZ;
        if (j == j2) {
            return 0;
        }
        if (j > j2) {
            return -1;
        }
        return 1;
    }

    public static final int compare$3(AComparatorS88S0000000_37 aComparatorS88S0000000_37, Object obj, Object obj2) {
        FrescoDomainLRUCache frescoDomainLRUCache = FrescoDomainLRUCache.LIZ;
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(FrescoDomainLRUCache.LIZIZ((String) obj)), Integer.valueOf(FrescoDomainLRUCache.LIZIZ((String) obj2)));
    }

    public static final int compare$1(AComparatorS88S0000000_37 aComparatorS88S0000000_37, Object obj, Object obj2) {
        InterfaceC1893970zHE interfaceC1893970zHE = (InterfaceC1893970zHE) obj;
        InterfaceC1893970zHE interfaceC1893970zHE2 = (InterfaceC1893970zHE) obj2;
        long timestamp = interfaceC1893970zHE.getTimestamp();
        long timestamp2 = interfaceC1893970zHE2.getTimestamp();
        if (C1893960zHD.LIZIZ) {
            int iLIZ = interfaceC1893970zHE.LIZ();
            int iLIZ2 = interfaceC1893970zHE2.LIZ();
            if (iLIZ == iLIZ2) {
                if (timestamp >= timestamp2) {
                    if (timestamp2 == timestamp) {
                        return 0;
                    }
                    return 1;
                }
                return -1;
            }
            if (iLIZ >= iLIZ2) {
                return 1;
            }
            return -1;
        }
        if (timestamp >= timestamp2) {
            if (timestamp2 == timestamp) {
                return 0;
            }
            return 1;
        }
        return -1;
    }
}
