package Y;

import com.bytedance.android.ec.core.widget.price.PriceBuilder;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.functions.Function1;

/* loaded from: classes46.dex */
public class AObjectS139S0000000_49 implements Function1 {
    public final int $t;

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

    public AObjectS139S0000000_49(int i) {
        this.$t = i;
    }

    public static final Object invoke$2(AObjectS139S0000000_49 aObjectS139S0000000_49, Object obj) {
        ((PriceBuilder) obj).setAutoResize(true);
        return null;
    }

    public static final Object invoke$3(AObjectS139S0000000_49 aObjectS139S0000000_49, Object obj) {
        ((PriceBuilder) obj).setAutoResize(true);
        return null;
    }

    public static final Object invoke$1(AObjectS139S0000000_49 aObjectS139S0000000_49, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(3, new AObjectS51S0000000_49(6));
        return callScope.onDefault(new AObjectS51S0000000_49(7));
    }

    public static final Object invoke$0(AObjectS139S0000000_49 aObjectS139S0000000_49, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(3, new AObjectS51S0000000_49(0));
        callScope.on(2, new AObjectS51S0000000_49(1));
        return callScope.onDefault(new AObjectS51S0000000_49(2));
    }
}
