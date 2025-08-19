package Y;

import com.bytedance.android.ec.core.widget.price.PriceBuilder;
import com.bytedance.android.livesdk.livecommerce.view.ECPriceView;
import com.bytedance.android.shopping.widget.PriceView;
import kotlin.jvm.functions.Function1;

/* loaded from: classes46.dex */
public class AObjectS13S0100001_49 implements Function1 {
    public final int $t;
    public float f1;
    public Object l0;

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

    public static final Object invoke$0(AObjectS13S0100001_49 aObjectS13S0100001_49, Object obj) {
        ((PriceBuilder) obj).setYuanSymbolTextSizeRatio(aObjectS13S0100001_49.f1 / ((ECPriceView) aObjectS13S0100001_49.l0).getTextSize());
        return null;
    }

    public static final Object invoke$1(AObjectS13S0100001_49 aObjectS13S0100001_49, Object obj) {
        ((PriceBuilder) obj).setYuanSymbolTextSizeRatio(aObjectS13S0100001_49.f1 / ((PriceView) aObjectS13S0100001_49.l0).getTextSize());
        return null;
    }

    public AObjectS13S0100001_49(Object obj, float f, int i) {
        this.$t = i;
        this.l0 = obj;
        this.f1 = f;
    }
}
