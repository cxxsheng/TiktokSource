package Y;

import com.bytedance.android.ec.core.widget.PriceView;
import com.bytedance.android.ec.core.widget.price.PriceBuilder;
import kotlin.jvm.functions.Function1;

/* loaded from: classes53.dex */
public class AObjectS11S0100001_7 implements Function1 {
    public final int $t;
    public float f1;
    public Object l0;

    public static final Object invoke$0(AObjectS11S0100001_7 aObjectS11S0100001_7, Object obj) {
        return ((PriceView) aObjectS11S0100001_7.l0).lambda$setPriceDecimalTextSize$11(aObjectS11S0100001_7.f1, (PriceBuilder) obj);
    }

    public static final Object invoke$1(AObjectS11S0100001_7 aObjectS11S0100001_7, Object obj) {
        return ((PriceView) aObjectS11S0100001_7.l0).lambda$setYangTextSize$4(aObjectS11S0100001_7.f1, (PriceBuilder) obj);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public AObjectS11S0100001_7(PriceView priceView, float f, int i) {
        this.$t = i;
        this.l0 = priceView;
        this.f1 = f;
    }
}
