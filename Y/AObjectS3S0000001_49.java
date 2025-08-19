package Y;

import com.bytedance.android.ec.core.widget.price.PriceBuilder;
import kotlin.jvm.functions.Function1;

/* loaded from: classes46.dex */
public class AObjectS3S0000001_49 implements Function1 {
    public final int $t;
    public float f0;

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
            case 5:
                return invoke$5(this, obj);
            default:
                return null;
        }
    }

    public AObjectS3S0000001_49(float f, int i) {
        this.$t = i;
        this.f0 = f;
    }

    public static final Object invoke$1(AObjectS3S0000001_49 aObjectS3S0000001_49, Object obj) {
        ((PriceBuilder) obj).setPrefixMarginRight((int) aObjectS3S0000001_49.f0);
        return null;
    }

    public static final Object invoke$2(AObjectS3S0000001_49 aObjectS3S0000001_49, Object obj) {
        ((PriceBuilder) obj).setYuanSymbolMarginRight((int) aObjectS3S0000001_49.f0);
        return null;
    }

    public static final Object invoke$4(AObjectS3S0000001_49 aObjectS3S0000001_49, Object obj) {
        ((PriceBuilder) obj).getTextView().setTextSize(0, aObjectS3S0000001_49.f0);
        return null;
    }

    public static final Object invoke$5(AObjectS3S0000001_49 aObjectS3S0000001_49, Object obj) {
        ((PriceBuilder) obj).setYuanSymbolMarginRight((int) aObjectS3S0000001_49.f0);
        return null;
    }

    public static final Object invoke$0(AObjectS3S0000001_49 aObjectS3S0000001_49, Object obj) {
        PriceBuilder priceBuilder = (PriceBuilder) obj;
        priceBuilder.setPriceDecimalTextSizeRatio(aObjectS3S0000001_49.f0 / priceBuilder.getTextView().getTextSize());
        return null;
    }

    public static final Object invoke$3(AObjectS3S0000001_49 aObjectS3S0000001_49, Object obj) {
        PriceBuilder priceBuilder = (PriceBuilder) obj;
        priceBuilder.setPrefixTextSizeRatio(aObjectS3S0000001_49.f0 / priceBuilder.getTextView().getTextSize());
        return null;
    }
}
