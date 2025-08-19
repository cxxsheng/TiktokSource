package Y;

import com.bytedance.android.ec.core.widget.PriceView;
import com.bytedance.android.ec.core.widget.price.PriceBuilder;
import kotlin.jvm.functions.Function1;

/* loaded from: classes53.dex */
public class AObjectS1S0001000_7 implements Function1 {
    public final int $t;
    public int i0;

    public static final Object invoke$0(AObjectS1S0001000_7 aObjectS1S0001000_7, Object obj) {
        return PriceView.lambda$setExtraTextColor$17(aObjectS1S0001000_7.i0, (PriceBuilder) obj);
    }

    public static final Object invoke$1(AObjectS1S0001000_7 aObjectS1S0001000_7, Object obj) {
        return PriceView.lambda$setPrefixTextColor$15(aObjectS1S0001000_7.i0, (PriceBuilder) obj);
    }

    public static final Object invoke$2(AObjectS1S0001000_7 aObjectS1S0001000_7, Object obj) {
        return PriceView.lambda$setPriceTextColor$12(aObjectS1S0001000_7.i0, (PriceBuilder) obj);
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
            default:
                return null;
        }
    }

    public AObjectS1S0001000_7(int i, int i2) {
        this.$t = i2;
        this.i0 = i;
    }
}
