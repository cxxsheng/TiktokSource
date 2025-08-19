package Y;

import X.C13NU;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate;
import java.util.Comparator;
import java.util.List;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS454S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public class AComparatorS818S0100000_40 implements Comparator {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ int compare$0(AComparatorS818S0100000_40 aComparatorS818S0100000_40, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS818S0100000_40.l0).invoke(obj, obj2)).intValue();
    }

    public static final /* synthetic */ int compare$1(AComparatorS818S0100000_40 aComparatorS818S0100000_40, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS818S0100000_40.l0).invoke(obj, obj2)).intValue();
    }

    public static final /* synthetic */ int compare$2(AComparatorS818S0100000_40 aComparatorS818S0100000_40, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS818S0100000_40.l0).invoke(obj, obj2)).intValue();
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return compare$0(this, obj, obj2);
            case 1:
                return compare$1(this, obj, obj2);
            case 2:
                return compare$2(this, obj, obj2);
            case 3:
                return compare$3(this, obj, obj2);
            case 4:
                return compare$4(this, obj, obj2);
            default:
                return 0;
        }
    }

    public AComparatorS818S0100000_40(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public AComparatorS818S0100000_40(Function2 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public AComparatorS818S0100000_40(AFLambdaS454S0000000_40 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public static final int compare$4(AComparatorS818S0100000_40 aComparatorS818S0100000_40, Object obj, Object obj2) {
        int iCompare = ((Comparator) aComparatorS818S0100000_40.l0).compare(obj, obj2);
        if (iCompare == 0) {
            boolean zLJII = PlayerSettingCenter.getReduceBitrateConfig().LJII();
            int bitRate = ((SimBitRate) obj).getBitRate();
            if (!zLJII) {
                bitRate = -bitRate;
            }
            Integer numValueOf = Integer.valueOf(bitRate);
            boolean zLJII2 = PlayerSettingCenter.getReduceBitrateConfig().LJII();
            int bitRate2 = ((SimBitRate) obj2).getBitRate();
            if (!zLJII2) {
                bitRate2 = -bitRate2;
            }
            return ComparisonsKt__ComparisonsKt.compareValues(numValueOf, Integer.valueOf(bitRate2));
        }
        return iCompare;
    }

    public static final int compare$3(AComparatorS818S0100000_40 aComparatorS818S0100000_40, Object obj, Object obj2) {
        SimBitRate simBitRate = (SimBitRate) obj;
        SimBitRate simBitRate2 = (SimBitRate) obj2;
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((List) aComparatorS818S0100000_40.l0).indexOf(Integer.valueOf(C13NU.LIZ(simBitRate.getQualityType(), simBitRate.getVideoWidth(), simBitRate.getVideoHeight(), simBitRate.getGearName())))), Integer.valueOf(((List) aComparatorS818S0100000_40.l0).indexOf(Integer.valueOf(C13NU.LIZ(simBitRate2.getQualityType(), simBitRate2.getVideoWidth(), simBitRate2.getVideoHeight(), simBitRate2.getGearName())))));
    }
}
