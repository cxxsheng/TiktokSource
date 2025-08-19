package Y;

import com.ss.aweme.paas.CallScope;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class AObjectS26S1000000_19 implements Function1 {
    public final int $t;
    public String s0;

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

    public AObjectS26S1000000_19(String str, int i) {
        this.$t = i;
        this.s0 = str;
    }

    public static final Object invoke$4(AObjectS26S1000000_19 aObjectS26S1000000_19, Object it) {
        String str = aObjectS26S1000000_19.s0;
        Intrinsics.checkNotNullParameter(it, "it");
        return TuplesKt.to(str, it);
    }

    public static final Object invoke$0(AObjectS26S1000000_19 aObjectS26S1000000_19, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(5, new ARunnableS40S1000000_19(aObjectS26S1000000_19.s0, 0));
        return callScope.onDefault(new ARunnableS147S0000000_10(11));
    }

    public static final Object invoke$1(AObjectS26S1000000_19 aObjectS26S1000000_19, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(5, new ARunnableS40S1000000_19(aObjectS26S1000000_19.s0, 1));
        return callScope.onDefault(new ARunnableS147S0000000_10(11));
    }

    public static final Object invoke$2(AObjectS26S1000000_19 aObjectS26S1000000_19, Object obj) {
        String str = aObjectS26S1000000_19.s0;
        CallScope callScope = (CallScope) obj;
        callScope.on(3, new AObjectS44S1000000_19(str, 0));
        return callScope.onDefault(new AObjectS44S1000000_19(str, 1));
    }

    public static final Object invoke$3(AObjectS26S1000000_19 aObjectS26S1000000_19, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(3, new AObjectS44S1000000_19(aObjectS26S1000000_19.s0, 2));
        return callScope.onDefault(new AObjectS28S0000000_19(13));
    }
}
