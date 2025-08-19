package X;

import com.bytedance.android.livesdk.dynamicstrategy.impl.source.DynamicStrategyFetcher;
import com.bytedance.android.livesdk.dynamicstrategy.impl.state.cloud.CloudFactorStore;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0s99, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class RunnableC1619880s99 implements Runnable {
    public static final RunnableC1619880s99 a = new RunnableC1619880s99();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        DynamicStrategyFetcher.INSTANCE.updateStrategyWhenLaunch(null);
        if (C929960aCN.LIZ.getValue().booleanValue()) {
            CloudFactorStore.LIZJ();
        }
    }
}
