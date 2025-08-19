package X;

import com.GlobalProxyLancet;
import com.bytedance.android.ec.ab.opt.IDefaultLocalConfig$initConfig$2;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* renamed from: X.0GCM, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C0GCM<Config> implements C0GCN {
    public final AtomicBoolean LIZ = new AtomicBoolean(false);
    public Config LIZIZ;

    public abstract Config LIZIZ();

    @Override // X.C0GCN
    public final Object LIZ(ContinuationImpl continuationImpl) {
        if (this.LIZ.compareAndSet(false, true)) {
            CoroutineScope coroutineScope = C0GCO.LIZ;
            if (ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                Object objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new IDefaultLocalConfig$initConfig$2(this, null), continuationImpl);
                if (objWithContext != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return Unit.INSTANCE;
                }
                return objWithContext;
            }
            this.LIZIZ = LIZIZ();
        }
        return Unit.INSTANCE;
    }
}
