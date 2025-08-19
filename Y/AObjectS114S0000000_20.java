package Y;

import com.ss.aweme.paas.CallScope;
import kotlin.jvm.functions.Function1;

/* loaded from: classes14.dex */
public class AObjectS114S0000000_20 implements Function1 {
    public final int $t;

    public static final Object invoke$1(AObjectS114S0000000_20 aObjectS114S0000000_20, Object obj) {
        return Integer.valueOf(((Integer) obj).intValue());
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

    public AObjectS114S0000000_20(int i) {
        this.$t = i;
    }

    public static final Object invoke$0(AObjectS114S0000000_20 aObjectS114S0000000_20, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(6, new AObjectS29S0000000_20(0));
        return callScope.onDefault(new AObjectS29S0000000_20(1));
    }
}
