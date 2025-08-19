package Y;

import X.AbstractC2228708hW;
import X.C08UB;
import X.C2077207yB;
import X.InterfaceC2327708xU;
import com.ss.android.ugc.aweme.o.oplayer.util.OVideoResolutionUtils;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.ugc.aweme.ChapterInfo;
import com.ss.ugc.aweme.CoCreatorStruct;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* loaded from: classes45.dex */
public class AComparatorS58S0000000_4 implements Comparator {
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
            case 8:
                return compare$8(this, t2, t3);
            case 9:
                return compare$9(this, t2, t3);
            case 10:
                return compare$10(this, t2, t3);
            default:
                return 0;
        }
    }

    public AComparatorS58S0000000_4(int i) {
        this.$t = i;
    }

    public static final int compare$0(AComparatorS58S0000000_4 aComparatorS58S0000000_4, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C08UB) obj).LIZ), Integer.valueOf(((C08UB) obj2).LIZ));
    }

    public static final int compare$1(AComparatorS58S0000000_4 aComparatorS58S0000000_4, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((ChapterInfo) obj).timestamp), Integer.valueOf(((ChapterInfo) obj2).timestamp));
    }

    public static final int compare$10(AComparatorS58S0000000_4 aComparatorS58S0000000_4, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(OVideoResolutionUtils.LIZLLL((ManualResolution) obj2)), Integer.valueOf(OVideoResolutionUtils.LIZLLL((ManualResolution) obj)));
    }

    public static final int compare$2(AComparatorS58S0000000_4 aComparatorS58S0000000_4, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((C2077207yB) obj).LIZ), Long.valueOf(((C2077207yB) obj2).LIZ));
    }

    public static final int compare$3(AComparatorS58S0000000_4 aComparatorS58S0000000_4, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((CoCreatorStruct) obj).index), Integer.valueOf(((CoCreatorStruct) obj2).index));
    }

    public static final int compare$4(AComparatorS58S0000000_4 aComparatorS58S0000000_4, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((ChapterInfo) obj).timestamp), Integer.valueOf(((ChapterInfo) obj2).timestamp));
    }

    public static final int compare$5(AComparatorS58S0000000_4 aComparatorS58S0000000_4, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((AbstractC2228708hW) obj2).priority()), Integer.valueOf(((AbstractC2228708hW) obj).priority()));
    }

    public static final int compare$6(AComparatorS58S0000000_4 aComparatorS58S0000000_4, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((AbstractC2228708hW) obj2).priority()), Integer.valueOf(((AbstractC2228708hW) obj).priority()));
    }

    public static final int compare$7(AComparatorS58S0000000_4 aComparatorS58S0000000_4, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((AbstractC2228708hW) obj2).priority()), Integer.valueOf(((AbstractC2228708hW) obj).priority()));
    }

    public static final int compare$8(AComparatorS58S0000000_4 aComparatorS58S0000000_4, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((AbstractC2228708hW) obj2).priority()), Integer.valueOf(((AbstractC2228708hW) obj).priority()));
    }

    public static final int compare$9(AComparatorS58S0000000_4 aComparatorS58S0000000_4, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((InterfaceC2327708xU) obj).getPriority()), Integer.valueOf(((InterfaceC2327708xU) obj2).getPriority()));
    }
}
