package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0npX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class RunnableC1453960npX implements Runnable {
    public static final RunnableC1453960npX a = new RunnableC1453960npX();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
        if (iPerformanceManager != null) {
            iPerformanceManager.releaseVideoPlayer();
        }
    }
}
