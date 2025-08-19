package Y;

import com.bytedance.android.ec.core.widget.price.PriceBuilder;
import kotlin.jvm.functions.Function1;

/* loaded from: classes46.dex */
public class AObjectS3S0010000_49 implements Function1 {
    public final int $t;
    public boolean z0;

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

    public AObjectS3S0010000_49(boolean z, int i) {
        this.$t = i;
        this.z0 = z;
    }

    public static final Object invoke$0(AObjectS3S0010000_49 aObjectS3S0010000_49, Object obj) {
        ((PriceBuilder) obj).setAutoResize(aObjectS3S0010000_49.z0);
        return null;
    }

    public static final Object invoke$1(AObjectS3S0010000_49 aObjectS3S0010000_49, Object obj) {
        ((PriceBuilder) obj).setYuanSymbolBold(aObjectS3S0010000_49.z0);
        return null;
    }

    public static final Object invoke$2(AObjectS3S0010000_49 aObjectS3S0010000_49, Object obj) {
        ((PriceBuilder) obj).setShowStrikeThrough(aObjectS3S0010000_49.z0);
        return null;
    }

    public static final Object invoke$3(AObjectS3S0010000_49 aObjectS3S0010000_49, Object obj) {
        ((PriceBuilder) obj).setYuanSymbolBold(aObjectS3S0010000_49.z0);
        return null;
    }

    public static final Object invoke$4(AObjectS3S0010000_49 aObjectS3S0010000_49, Object obj) {
        ((PriceBuilder) obj).setHideYuanSymbol(aObjectS3S0010000_49.z0);
        return null;
    }
}
