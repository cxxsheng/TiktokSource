package Y;

import X.C766180Tun;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.score.RecommendFeedQualityServiceImpl;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class AComparatorS788S0100000_1 implements Comparator {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ int compare$0(AComparatorS788S0100000_1 aComparatorS788S0100000_1, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS788S0100000_1.l0).invoke(obj, obj2)).intValue();
    }

    public static final /* synthetic */ int compare$4(AComparatorS788S0100000_1 aComparatorS788S0100000_1, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS788S0100000_1.l0).invoke(obj, obj2)).intValue();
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

    public AComparatorS788S0100000_1(Function2 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public AComparatorS788S0100000_1(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final int compare$1(AComparatorS788S0100000_1 aComparatorS788S0100000_1, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Float.valueOf(((RecommendFeedQualityServiceImpl) aComparatorS788S0100000_1.l0).LIZ((Aweme) obj2)), Float.valueOf(((RecommendFeedQualityServiceImpl) aComparatorS788S0100000_1.l0).LIZ((Aweme) obj)));
    }

    public static final int compare$2(AComparatorS788S0100000_1 aComparatorS788S0100000_1, Object obj, Object obj2) {
        int iIntValue;
        Integer num = (Integer) ((Map) aComparatorS788S0100000_1.l0).get(((Effect) obj2).getEffectId());
        int iIntValue2 = 0;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        Integer numValueOf = Integer.valueOf(iIntValue);
        Integer num2 = (Integer) ((Map) aComparatorS788S0100000_1.l0).get(((Effect) obj).getEffectId());
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        }
        return ComparisonsKt__ComparisonsKt.compareValues(numValueOf, Integer.valueOf(iIntValue2));
    }

    public static final int compare$3(AComparatorS788S0100000_1 aComparatorS788S0100000_1, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Float.valueOf(((C766180Tun) ((List) aComparatorS788S0100000_1.l0).get(((Number) obj).intValue())).LIZIZ), Float.valueOf(((C766180Tun) ((List) aComparatorS788S0100000_1.l0).get(((Number) obj2).intValue())).LIZIZ));
    }
}
