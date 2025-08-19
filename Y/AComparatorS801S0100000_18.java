package Y;

import android.text.Editable;
import java.util.Comparator;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class AComparatorS801S0100000_18 implements Comparator {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ int compare$1(AComparatorS801S0100000_18 aComparatorS801S0100000_18, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS801S0100000_18.l0).invoke(obj, obj2)).intValue();
    }

    public static final /* synthetic */ int compare$2(AComparatorS801S0100000_18 aComparatorS801S0100000_18, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS801S0100000_18.l0).invoke(obj, obj2)).intValue();
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return compare$0(this, obj, obj2);
            case 1:
                return compare$1(this, obj, obj2);
            case 2:
                return compare$2(this, obj, obj2);
            default:
                return 0;
        }
    }

    public AComparatorS801S0100000_18(Function2 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public AComparatorS801S0100000_18(Editable editable, int i) {
        this.$t = i;
        this.l0 = editable;
    }

    public static final int compare$0(AComparatorS801S0100000_18 aComparatorS801S0100000_18, Object obj, Object obj2) {
        Editable editable = (Editable) aComparatorS801S0100000_18.l0;
        return editable.getSpanStart(obj) - editable.getSpanStart(obj2);
    }
}
