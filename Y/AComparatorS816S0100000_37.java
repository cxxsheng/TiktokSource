package Y;

import com.bytedance.android.ecom.arch.slice.render.widget.drawchild.SlcDrawChildHelper;
import java.util.Comparator;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public class AComparatorS816S0100000_37 implements Comparator {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ int compare$0(AComparatorS816S0100000_37 aComparatorS816S0100000_37, Object obj, Object obj2) {
        return ((Number) ((Function2) aComparatorS816S0100000_37.l0).invoke(obj, obj2)).intValue();
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return compare$0(this, obj, obj2);
            case 1:
                return compare$1(this, obj, obj2);
            default:
                return 0;
        }
    }

    public AComparatorS816S0100000_37(Function2 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public AComparatorS816S0100000_37(SlcDrawChildHelper slcDrawChildHelper, int i) {
        this.$t = i;
        this.l0 = slcDrawChildHelper;
    }

    public static final int compare$1(AComparatorS816S0100000_37 aComparatorS816S0100000_37, Object obj, Object obj2) {
        Integer num = ((SlcDrawChildHelper) aComparatorS816S0100000_37.l0).LIZJ().get(obj);
        Integer num2 = 0;
        if (num == null) {
            num = num2;
        }
        Integer num3 = ((SlcDrawChildHelper) aComparatorS816S0100000_37.l0).LIZJ().get(obj2);
        if (num3 != null) {
            num2 = num3;
        }
        return num.intValue() - num2.intValue();
    }
}
