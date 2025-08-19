package Y;

import X.C2246341CpJ;
import X.C2250971Cwm;
import X.C2251091Cwy;
import com.ss.android.ugc.aweme.classpreload.experiment.PreloadClassConfig;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* loaded from: classes44.dex */
public class AComparatorS97S0000000_48 implements Comparator {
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
            default:
                return 0;
        }
    }

    public AComparatorS97S0000000_48(int i) {
        this.$t = i;
    }

    public static final int compare$3(AComparatorS97S0000000_48 aComparatorS97S0000000_48, Object obj, Object obj2) {
        return ((PreloadClassConfig) obj).LIZLLL() - ((PreloadClassConfig) obj2).LIZLLL();
    }

    public static final int compare$0(AComparatorS97S0000000_48 aComparatorS97S0000000_48, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((C2246341CpJ) obj).a.getOrderIndex()), Long.valueOf(((C2246341CpJ) obj2).a.getOrderIndex()));
    }

    public static final int compare$1(AComparatorS97S0000000_48 aComparatorS97S0000000_48, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((C2246341CpJ) obj).a.getOrderIndex()), Long.valueOf(((C2246341CpJ) obj2).a.getOrderIndex()));
    }

    public static final int compare$2(AComparatorS97S0000000_48 aComparatorS97S0000000_48, Object obj, Object obj2) {
        int iIntValue;
        Integer numLJIIIZ;
        Integer numLJIIIZ2;
        C2251091Cwy c2251091Cwy = ((C2250971Cwm) obj2).LIZ;
        int iIntValue2 = 0;
        if (c2251091Cwy != null && (numLJIIIZ2 = c2251091Cwy.LJIIIZ()) != null) {
            iIntValue = numLJIIIZ2.intValue();
        } else {
            iIntValue = 0;
        }
        Integer numValueOf = Integer.valueOf(iIntValue);
        C2251091Cwy c2251091Cwy2 = ((C2250971Cwm) obj).LIZ;
        if (c2251091Cwy2 != null && (numLJIIIZ = c2251091Cwy2.LJIIIZ()) != null) {
            iIntValue2 = numLJIIIZ.intValue();
        }
        return ComparisonsKt__ComparisonsKt.compareValues(numValueOf, Integer.valueOf(iIntValue2));
    }
}
