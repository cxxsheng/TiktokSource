package Y;

import X.AbstractC1004470c8Y;
import X.AbstractC999390c0M;
import X.C1020290cY4;
import X.C974010bLQ;
import com.bytedance.gamecp.cloudgame_impl.providerv2.base.CloudGameRuntimeProvider;
import com.ss.android.ugc.aweme.poi.dcard.DCardStats;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.Comparator;
import java.util.Map;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.reflect.KClass;

/* loaded from: classes17.dex */
public class AComparatorS76S0000000_23 implements Comparator {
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
            case 5:
                return compare$5(this, t2, t3);
            case 6:
                return compare$6(this, t2, t3);
            case 7:
                return compare$7(this, t2, t3);
            default:
                return 0;
        }
    }

    public AComparatorS76S0000000_23(int i) {
        this.$t = i;
    }

    public static final int compare$5(AComparatorS76S0000000_23 aComparatorS76S0000000_23, Object obj, Object obj2) {
        AbstractC999390c0M abstractC999390c0M = (AbstractC999390c0M) obj;
        AbstractC999390c0M abstractC999390c0M2 = (AbstractC999390c0M) obj2;
        if (abstractC999390c0M != null && abstractC999390c0M2 != null) {
            return abstractC999390c0M.LIZLLL - abstractC999390c0M2.LIZLLL;
        }
        return 0;
    }

    public static final int compare$0(AComparatorS76S0000000_23 aComparatorS76S0000000_23, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((AbstractC1004470c8Y) obj2).getShowTimeStamp()), Long.valueOf(((AbstractC1004470c8Y) obj).getShowTimeStamp()));
    }

    public static final int compare$2(AComparatorS76S0000000_23 aComparatorS76S0000000_23, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((ImageUrlStruct) obj).index), Integer.valueOf(((ImageUrlStruct) obj2).index));
    }

    public static final int compare$3(AComparatorS76S0000000_23 aComparatorS76S0000000_23, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((C974010bLQ) obj).LJFF), Long.valueOf(((C974010bLQ) obj2).LJFF));
    }

    public static final int compare$4(AComparatorS76S0000000_23 aComparatorS76S0000000_23, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((DCardStats) obj2).getLastSelectTimestamp()), Long.valueOf(((DCardStats) obj).getLastSelectTimestamp()));
    }

    public static final int compare$1(AComparatorS76S0000000_23 aComparatorS76S0000000_23, Object obj, Object obj2) {
        C1020290cY4 c1020290cY4 = (C1020290cY4) ((Map.Entry) obj).getValue();
        Long lValueOf = Long.valueOf(-((c1020290cY4.LIZIZ - c1020290cY4.LIZ) - c1020290cY4.LIZJ));
        C1020290cY4 c1020290cY42 = (C1020290cY4) ((Map.Entry) obj2).getValue();
        return ComparisonsKt__ComparisonsKt.compareValues(lValueOf, Long.valueOf(-((c1020290cY42.LIZIZ - c1020290cY42.LIZ) - c1020290cY42.LIZJ)));
    }

    public static final int compare$6(AComparatorS76S0000000_23 aComparatorS76S0000000_23, Object obj, Object obj2) {
        int iPriority;
        CloudGameRuntimeProvider cloudGameRuntimeProvider = (CloudGameRuntimeProvider) obj.getClass().getAnnotation(CloudGameRuntimeProvider.class);
        int iPriority2 = 0;
        if (cloudGameRuntimeProvider != null) {
            iPriority = cloudGameRuntimeProvider.priority();
        } else {
            iPriority = 0;
        }
        Integer numValueOf = Integer.valueOf(iPriority);
        CloudGameRuntimeProvider cloudGameRuntimeProvider2 = (CloudGameRuntimeProvider) obj2.getClass().getAnnotation(CloudGameRuntimeProvider.class);
        if (cloudGameRuntimeProvider2 != null) {
            iPriority2 = cloudGameRuntimeProvider2.priority();
        }
        return ComparisonsKt__ComparisonsKt.compareValues(numValueOf, Integer.valueOf(iPriority2));
    }

    public static final int compare$7(AComparatorS76S0000000_23 aComparatorS76S0000000_23, Object obj, Object obj2) {
        int iPriority;
        CloudGameRuntimeProvider cloudGameRuntimeProvider = (CloudGameRuntimeProvider) JvmClassMappingKt.getJavaClass((KClass) obj).getAnnotation(CloudGameRuntimeProvider.class);
        int iPriority2 = 0;
        if (cloudGameRuntimeProvider != null) {
            iPriority = cloudGameRuntimeProvider.priority();
        } else {
            iPriority = 0;
        }
        Integer numValueOf = Integer.valueOf(iPriority);
        CloudGameRuntimeProvider cloudGameRuntimeProvider2 = (CloudGameRuntimeProvider) JvmClassMappingKt.getJavaClass((KClass) obj2).getAnnotation(CloudGameRuntimeProvider.class);
        if (cloudGameRuntimeProvider2 != null) {
            iPriority2 = cloudGameRuntimeProvider2.priority();
        }
        return ComparisonsKt__ComparisonsKt.compareValues(numValueOf, Integer.valueOf(iPriority2));
    }
}
