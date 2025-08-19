package Y;

import X.AnonymousClass0971;
import com.GlobalProxyLancet;
import io.github.alexzhirkevich.compottie.LottieComposition;
import io.github.alexzhirkevich.compottie.LruMap$getOrPutSuspend$2;
import java.util.ArrayList;
import java.util.HashSet;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes45.dex */
public class AObjectS14S0000000_4 implements Function0 {
    public final int $t;

    public static final Object invoke$2(AObjectS14S0000000_4 aObjectS14S0000000_4) {
        return Boolean.FALSE;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            default:
                return null;
        }
    }

    public static final Object invoke$3(AObjectS14S0000000_4 aObjectS14S0000000_4) {
        return Boolean.FALSE;
    }

    public AObjectS14S0000000_4(int i) {
        this.$t = i;
    }

    public static final Object invoke$4(AObjectS14S0000000_4 aObjectS14S0000000_4) {
        return new AnonymousClass0971() { // from class: X.0970
            public final C02RG<LottieComposition> LIZ = new C02RG<>(0);

            @Override // X.AnonymousClass0971
            public final Object LIZ(Object obj, Function1<? super Continuation<? super LottieComposition>, ? extends Object> function1, Continuation<? super LottieComposition> continuation) {
                if (obj == null) {
                    return function1.invoke(continuation);
                }
                C02RG<LottieComposition> c02rg = this.LIZ;
                return c02rg.c.LIZ(obj, new LruMap$getOrPutSuspend$2(c02rg, obj, function1, null), continuation);
            }
        };
    }

    public static final Object invoke$0(AObjectS14S0000000_4 aObjectS14S0000000_4) {
        return TypeIntrinsics.asMutableCollection(new ArrayList());
    }

    public static final Object invoke$1(AObjectS14S0000000_4 aObjectS14S0000000_4) {
        return TypeIntrinsics.asMutableCollection(new HashSet());
    }

    public static final Object invoke$5(AObjectS14S0000000_4 aObjectS14S0000000_4) {
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"));
    }

    public static final Object invoke$6(AObjectS14S0000000_4 aObjectS14S0000000_4) {
        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"));
    }
}
