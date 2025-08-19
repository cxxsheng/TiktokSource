package Y;

import com.ss.aweme.paas.CallScope;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public class AObjectS105S0000000_10 implements Function1 {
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

    public AObjectS105S0000000_10(int i) {
        this.$t = i;
    }

    public static final Object invoke$0(AObjectS105S0000000_10 aObjectS105S0000000_10, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(5, new AObjectS35S0000000_27(13));
        return callScope.onDefault(new AObjectS19S0000000_10(0));
    }

    public static final Object invoke$1(AObjectS105S0000000_10 aObjectS105S0000000_10, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(5, new AObjectS19S0000000_10(1));
        return callScope.onDefault(new AObjectS19S0000000_10(2));
    }

    public static final Object invoke$2(AObjectS105S0000000_10 aObjectS105S0000000_10, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(4, new AObjectS19S0000000_10(3));
        return callScope.onDefault(new AObjectS19S0000000_10(4));
    }

    public static final Object invoke$3(AObjectS105S0000000_10 aObjectS105S0000000_10, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(1, new AObjectS19S0000000_10(5));
        return callScope.onDefault(new AObjectS19S0000000_10(6));
    }
}
