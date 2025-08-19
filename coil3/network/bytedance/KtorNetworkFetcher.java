package coil3.network.bytedance;

import X.C969360bDv;
import X.C969370bDw;
import X.InterfaceC969350bDu;
import coil3.network.NetworkFetcher$Factory$1;
import coil3.network.NetworkFetcher$Factory$2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

/* loaded from: classes17.dex */
public final class KtorNetworkFetcher {
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0bDv] */
    public static final C969360bDv LIZ() {
        final AFLambdaS321S0000000_23 aFLambdaS321S0000000_23 = AFLambdaS321S0000000_23.get$arr$(1);
        return new InterfaceC969350bDu<C969370bDw>(aFLambdaS321S0000000_23) { // from class: X.0bDv
            public final Lazy<InterfaceC969390bDy> LIZ;
            public final Lazy<InterfaceC972180bIT> LIZIZ;

            {
                NetworkFetcher$Factory$1 networkFetcher$Factory$1 = NetworkFetcher$Factory$1.INSTANCE;
                final NetworkFetcher$Factory$2 networkFetcher$Factory$2 = NetworkFetcher$Factory$2.INSTANCE;
                this.LIZ = LazyKt__LazyJVMKt.lazy(aFLambdaS321S0000000_23);
                this.LIZIZ = LazyKt__LazyJVMKt.lazy(networkFetcher$Factory$1);
                new Object(networkFetcher$Factory$2) { // from class: X.0bDz
                    public final Function1<? super P, ? extends T> LIZ;

                    {
                        this.LIZ = networkFetcher$Factory$2;
                    }
                };
            }
        };
    }
}
