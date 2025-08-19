package Y;

import com.bytedance.android.ec.core.widget.PriceView;
import com.bytedance.android.ec.core.widget.price.PriceBuilder;
import kotlin.jvm.functions.Function1;

/* loaded from: classes53.dex */
public class AObjectS0S0000001_7 implements Function1 {
    public final int $t;
    public float f0;

    public static final Object invoke$0(AObjectS0S0000001_7 aObjectS0S0000001_7, Object obj) {
        return PriceView.lambda$setDeleteLineWidth$0(aObjectS0S0000001_7.f0, (PriceBuilder) obj);
    }

    public static final Object invoke$1(AObjectS0S0000001_7 aObjectS0S0000001_7, Object obj) {
        return PriceView.lambda$setSpaceSize$13(aObjectS0S0000001_7.f0, (PriceBuilder) obj);
    }

    public static final Object invoke$2(AObjectS0S0000001_7 aObjectS0S0000001_7, Object obj) {
        return PriceView.lambda$setPriceTextSize$5(aObjectS0S0000001_7.f0, (PriceBuilder) obj);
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
            default:
                return null;
        }
    }

    public AObjectS0S0000001_7(float f, int i) {
        this.$t = i;
        this.f0 = f;
    }

    public static final Object invoke$3(AObjectS0S0000001_7 aObjectS0S0000001_7, Object obj) {
        PriceBuilder priceBuilder = (PriceBuilder) obj;
        priceBuilder.setSuffixTextSizeRatio(aObjectS0S0000001_7.f0 / (priceBuilder.getTextView().getTextSize() * priceBuilder.getSuffixTextSizeRatio()));
        return null;
    }
}
