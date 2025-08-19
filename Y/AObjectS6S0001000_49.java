package Y;

import com.bytedance.android.ec.core.widget.price.PriceBuilder;
import kotlin.jvm.functions.Function1;

/* loaded from: classes46.dex */
public class AObjectS6S0001000_49 implements Function1 {
    public final int $t;
    public int i0;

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

    public AObjectS6S0001000_49(int i, int i2) {
        this.$t = i2;
        this.i0 = i;
    }

    public static final Object invoke$1(AObjectS6S0001000_49 aObjectS6S0001000_49, Object obj) {
        int i = aObjectS6S0001000_49.i0;
        PriceBuilder priceBuilder = (PriceBuilder) obj;
        priceBuilder.setPriceTextColor(i);
        priceBuilder.setStrikeThroughColor(i);
        return null;
    }

    public static final Object invoke$2(AObjectS6S0001000_49 aObjectS6S0001000_49, Object obj) {
        ((PriceBuilder) obj).setSuffixTextColor(aObjectS6S0001000_49.i0);
        return null;
    }

    public static final Object invoke$0(AObjectS6S0001000_49 aObjectS6S0001000_49, Object obj) {
        int i = aObjectS6S0001000_49.i0;
        PriceBuilder priceBuilder = (PriceBuilder) obj;
        priceBuilder.setPriceTextColor(i);
        priceBuilder.setPrefixTextColor(i);
        priceBuilder.setSuffixTextColor(i);
        priceBuilder.setStrikeThroughColor(i);
        return null;
    }
}
