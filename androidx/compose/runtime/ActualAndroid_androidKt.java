package androidx.compose.runtime;

import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;

/* loaded from: classes54.dex */
public final class ActualAndroid_androidKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(16));
    public static final long LIZIZ;

    static {
        long id;
        try {
            id = ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()).getId();
        } catch (Exception unused) {
            id = -1;
        }
        LIZIZ = id;
    }
}
