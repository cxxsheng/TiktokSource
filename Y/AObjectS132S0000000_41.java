package Y;

import com.GlobalProxyLancet;
import com.ss.aweme.paas.CallScope;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public class AObjectS132S0000000_41 implements Function1 {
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
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            default:
                return null;
        }
    }

    public AObjectS132S0000000_41(int i) {
        this.$t = i;
    }

    public static final Object invoke$0(AObjectS132S0000000_41 aObjectS132S0000000_41, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static final Object invoke$5(AObjectS132S0000000_41 aObjectS132S0000000_41, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static final Object invoke$6(AObjectS132S0000000_41 aObjectS132S0000000_41, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static final Object invoke$7(AObjectS132S0000000_41 aObjectS132S0000000_41, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static final Object invoke$8(AObjectS132S0000000_41 aObjectS132S0000000_41, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS132S0000000_41 aObjectS132S0000000_41, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getSecond();
    }

    public static final Object invoke$10(AObjectS132S0000000_41 aObjectS132S0000000_41, Object obj) {
        Throwable th = (Throwable) obj;
        if (th != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$9(AObjectS132S0000000_41 aObjectS132S0000000_41, Object obj) {
        Throwable th = (Throwable) obj;
        if (th != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS132S0000000_41 aObjectS132S0000000_41, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(2, new ARunnableS156S0000000_28(2));
        return callScope.onDefault(new ARunnableS164S0000000_41(0));
    }

    public static final Object invoke$3(AObjectS132S0000000_41 aObjectS132S0000000_41, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(2, new ARunnableS156S0000000_28(2));
        return callScope.onDefault(new ARunnableS164S0000000_41(4));
    }

    public static final Object invoke$4(AObjectS132S0000000_41 aObjectS132S0000000_41, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(5, new ARunnableS156S0000000_28(2));
        return callScope.onDefault(new ARunnableS164S0000000_41(3));
    }
}
