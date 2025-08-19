package Y;

import com.ss.aweme.paas.CallScope;
import kotlin.jvm.functions.Function1;

/* loaded from: classes50.dex */
public class AObjectS143S0000000_53 implements Function1 {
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
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            default:
                return null;
        }
    }

    public AObjectS143S0000000_53(int i) {
        this.$t = i;
    }

    public static final Object invoke$0(AObjectS143S0000000_53 aObjectS143S0000000_53, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(3, new AObjectS54S0000000_53(0));
        callScope.on(2, new AObjectS54S0000000_53(1));
        callScope.on(1, new AObjectS54S0000000_53(2));
        return callScope.onDefault(new AObjectS54S0000000_53(3));
    }

    public static final Object invoke$1(AObjectS143S0000000_53 aObjectS143S0000000_53, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(3, new AObjectS54S0000000_53(4));
        callScope.on(2, new AObjectS54S0000000_53(5));
        callScope.on(1, new AObjectS54S0000000_53(6));
        return callScope.onDefault(new AObjectS54S0000000_53(7));
    }

    public static final Object invoke$2(AObjectS143S0000000_53 aObjectS143S0000000_53, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(3, new AObjectS54S0000000_53(8));
        callScope.on(4, new AObjectS54S0000000_53(9));
        return callScope.onDefault(new AObjectS54S0000000_53(10));
    }

    public static final Object invoke$3(AObjectS143S0000000_53 aObjectS143S0000000_53, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(3, new AObjectS54S0000000_53(11));
        callScope.on(2, new AObjectS54S0000000_53(12));
        return callScope.onDefault(new AObjectS54S0000000_53(13));
    }

    public static final Object invoke$4(AObjectS143S0000000_53 aObjectS143S0000000_53, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(1, new AObjectS54S0000000_53(14));
        callScope.on(2, new AObjectS54S0000000_53(15));
        callScope.on(3, new AObjectS54S0000000_53(16));
        return callScope.onDefault(new AObjectS54S0000000_53(17));
    }

    public static final Object invoke$5(AObjectS143S0000000_53 aObjectS143S0000000_53, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(2, new AObjectS54S0000000_53(20));
        callScope.on(3, new AObjectS54S0000000_53(18));
        return callScope.onDefault(new AObjectS54S0000000_53(19));
    }

    public static final Object invoke$6(AObjectS143S0000000_53 aObjectS143S0000000_53, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(3, new AObjectS54S0000000_53(51));
        callScope.on(2, new AObjectS54S0000000_53(52));
        callScope.on(1, new AObjectS54S0000000_53(53));
        return callScope.onDefault(new AObjectS54S0000000_53(54));
    }
}
