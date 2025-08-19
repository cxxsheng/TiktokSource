package Y;

import com.bytedance.android.ec.core.widget.price.PriceBuilder;
import com.bytedance.android.ec.core.widget.price.PriceFormatter;
import kotlin.jvm.functions.Function1;

/* loaded from: classes46.dex */
public class AObjectS28S1000000_49 implements Function1 {
    public final int $t;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public AObjectS28S1000000_49(String str, int i) {
        this.$t = i;
        this.s0 = str;
    }

    public static final Object invoke$0(AObjectS28S1000000_49 aObjectS28S1000000_49, Object obj) {
        ((PriceBuilder) obj).setSuffixText(aObjectS28S1000000_49.s0);
        return null;
    }

    public static final Object invoke$3(AObjectS28S1000000_49 aObjectS28S1000000_49, Object obj) {
        ((PriceBuilder) obj).setSuffixText(aObjectS28S1000000_49.s0);
        return null;
    }

    public static final Object invoke$1(AObjectS28S1000000_49 aObjectS28S1000000_49, Object obj) {
        ((PriceBuilder) obj).setPriceInFen(Long.valueOf(PriceFormatter.convertPriceFromStringToLong(aObjectS28S1000000_49.s0)));
        return null;
    }

    public static final Object invoke$2(AObjectS28S1000000_49 aObjectS28S1000000_49, Object obj) {
        ((PriceBuilder) obj).setPriceInFen(Long.valueOf(PriceFormatter.convertPriceFromStringToLong(aObjectS28S1000000_49.s0)));
        return null;
    }
}
