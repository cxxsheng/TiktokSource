package Y;

import X.C0IQX;
import X.C471630IUs;
import com.minigame.merge.miniapp.titlemenu.BdpMenuItem;
import com.tt.miniapp.storage.kv.AbsKVStorage;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes4.dex */
public class AComparatorS65S0000000_11 implements Comparator {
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
            default:
                return 0;
        }
    }

    public AComparatorS65S0000000_11(int i) {
        this.$t = i;
    }

    public static final int compare$2(AComparatorS65S0000000_11 aComparatorS65S0000000_11, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C471630IUs) obj2).LIZJ()), Integer.valueOf(((C471630IUs) obj).LIZJ()));
    }

    public static final int compare$3(AComparatorS65S0000000_11 aComparatorS65S0000000_11, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Float.valueOf(((BdpMenuItem) obj).getOrderId()), Float.valueOf(((BdpMenuItem) obj2).getOrderId()));
    }

    public static final int compare$4(AComparatorS65S0000000_11 aComparatorS65S0000000_11, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Float.valueOf(((BdpMenuItem) obj).getOrderId()), Float.valueOf(((BdpMenuItem) obj2).getOrderId()));
    }

    public static final int compare$5(AComparatorS65S0000000_11 aComparatorS65S0000000_11, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C0IQX) obj).LIZ), Integer.valueOf(((C0IQX) obj2).LIZ));
    }

    public static final int compare$0(AComparatorS65S0000000_11 aComparatorS65S0000000_11, Object obj, Object obj2) {
        long jLongValue;
        Long longOrNull;
        Long longOrNull2;
        String value = ((AbsKVStorage) obj).getValue("__timestamp__");
        long jLongValue2 = 0;
        if (value != null && (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(value)) != null) {
            jLongValue = longOrNull2.longValue();
        } else {
            jLongValue = 0;
        }
        Long lValueOf = Long.valueOf(jLongValue);
        String value2 = ((AbsKVStorage) obj2).getValue("__timestamp__");
        if (value2 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(value2)) != null) {
            jLongValue2 = longOrNull.longValue();
        }
        return ComparisonsKt__ComparisonsKt.compareValues(lValueOf, Long.valueOf(jLongValue2));
    }

    public static final int compare$1(AComparatorS65S0000000_11 aComparatorS65S0000000_11, Object obj, Object obj2) {
        long jLongValue;
        Long longOrNull;
        Long longOrNull2;
        String value = ((AbsKVStorage) obj).getValue("__timestamp__");
        long jLongValue2 = 0;
        if (value != null && (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(value)) != null) {
            jLongValue = longOrNull2.longValue();
        } else {
            jLongValue = 0;
        }
        Long lValueOf = Long.valueOf(jLongValue);
        String value2 = ((AbsKVStorage) obj2).getValue("__timestamp__");
        if (value2 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(value2)) != null) {
            jLongValue2 = longOrNull.longValue();
        }
        return ComparisonsKt__ComparisonsKt.compareValues(lValueOf, Long.valueOf(jLongValue2));
    }
}
