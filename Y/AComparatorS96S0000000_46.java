package Y;

import X.C1AJZ;
import X.C2199011AvA;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.Quality;
import com.ss.android.ugc.aweme.miniluna.idl.media.BitRateInfo;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* loaded from: classes42.dex */
public class AComparatorS96S0000000_46 implements Comparator {
    public final int $t;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return compare$0(this, obj, obj2);
            case 1:
                return compare$1(this, obj, obj2);
            default:
                return 0;
        }
    }

    public AComparatorS96S0000000_46(int i) {
        this.$t = i;
    }

    public static final int compare$0(AComparatorS96S0000000_46 aComparatorS96S0000000_46, Object obj, Object obj2) {
        C1AJZ c1ajz = (C1AJZ) obj;
        C1AJZ c1ajz2 = (C1AJZ) obj2;
        int i = c1ajz.LIZ - c1ajz2.LIZ;
        if (i == 0) {
            return c1ajz.LIZIZ - c1ajz2.LIZIZ;
        }
        return i;
    }

    public static final int compare$1(AComparatorS96S0000000_46 aComparatorS96S0000000_46, Object obj, Object obj2) {
        C2199011AvA c2199011AvA = Quality.Companion;
        return ComparisonsKt__ComparisonsKt.compareValues(C2199011AvA.LIZ(c2199011AvA, ((BitRateInfo) obj).getQuality()), C2199011AvA.LIZ(c2199011AvA, ((BitRateInfo) obj2).getQuality()));
    }
}
