package Y;

import com.bytedance.android.ec.core.widget.PriceView;
import com.bytedance.android.ec.core.widget.price.PriceBuilder;
import com.bytedance.android.ec.core.widget.price.PriceFormatter;
import kotlin.jvm.functions.Function1;

/* loaded from: classes53.dex */
public class AObjectS20S1000000_7 implements Function1 {
    public final int $t;
    public String s0;

    public static final Object invoke$0(AObjectS20S1000000_7 aObjectS20S1000000_7, Object obj) {
        return PriceView.lambda$setPrefixText$14(aObjectS20S1000000_7.s0, (PriceBuilder) obj);
    }

    public static final Object invoke$1(AObjectS20S1000000_7 aObjectS20S1000000_7, Object obj) {
        return PriceView.lambda$setExtraText$16(aObjectS20S1000000_7.s0, (PriceBuilder) obj);
    }

    public static final Object invoke$2(AObjectS20S1000000_7 aObjectS20S1000000_7, Object obj) {
        return PriceView.lambda$setMaxPriceText$3(aObjectS20S1000000_7.s0, (PriceBuilder) obj);
    }

    public static final Object invoke$3(AObjectS20S1000000_7 aObjectS20S1000000_7, Object obj) {
        return PriceView.lambda$setPriceText$2(aObjectS20S1000000_7.s0, (PriceBuilder) obj);
    }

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
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public AObjectS20S1000000_7(String str, int i) {
        this.$t = i;
        this.s0 = str;
    }

    public static final Object invoke$4(AObjectS20S1000000_7 aObjectS20S1000000_7, Object obj) {
        ((PriceBuilder) obj).setPriceInFenMax(Long.valueOf(PriceFormatter.convertPriceFromStringToLong(aObjectS20S1000000_7.s0)));
        return null;
    }
}
