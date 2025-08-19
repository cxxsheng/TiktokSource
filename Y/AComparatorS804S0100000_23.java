package Y;

import android.text.SpannableStringBuilder;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public class AComparatorS804S0100000_23 implements Comparator {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ int compare$0(AComparatorS804S0100000_23 aComparatorS804S0100000_23, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS804S0100000_23.l0).invoke(obj, obj2)).intValue();
    }

    public static final /* synthetic */ int compare$1(AComparatorS804S0100000_23 aComparatorS804S0100000_23, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS804S0100000_23.l0).invoke(obj, obj2)).intValue();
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
            case 5:
                return compare$5(this, obj, obj2);
            default:
                return 0;
        }
    }

    public AComparatorS804S0100000_23(Function2 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public AComparatorS804S0100000_23(SpannableStringBuilder spannableStringBuilder, int i) {
        this.$t = i;
        this.l0 = spannableStringBuilder;
    }

    public static final int compare$2(AComparatorS804S0100000_23 aComparatorS804S0100000_23, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((SpannableStringBuilder) aComparatorS804S0100000_23.l0).getSpanStart(obj)), Integer.valueOf(((SpannableStringBuilder) aComparatorS804S0100000_23.l0).getSpanStart(obj2)));
    }

    public static final int compare$3(AComparatorS804S0100000_23 aComparatorS804S0100000_23, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((SpannableStringBuilder) aComparatorS804S0100000_23.l0).getSpanStart(obj)), Integer.valueOf(((SpannableStringBuilder) aComparatorS804S0100000_23.l0).getSpanStart(obj2)));
    }

    public static final int compare$4(AComparatorS804S0100000_23 aComparatorS804S0100000_23, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((SpannableStringBuilder) aComparatorS804S0100000_23.l0).getSpanStart(obj)), Integer.valueOf(((SpannableStringBuilder) aComparatorS804S0100000_23.l0).getSpanStart(obj2)));
    }

    public static final int compare$5(AComparatorS804S0100000_23 aComparatorS804S0100000_23, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((SpannableStringBuilder) aComparatorS804S0100000_23.l0).getSpanStart(obj)), Integer.valueOf(((SpannableStringBuilder) aComparatorS804S0100000_23.l0).getSpanStart(obj2)));
    }
}
