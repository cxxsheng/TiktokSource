package X;

import com.bytedance.android.live.ai.impl.services.liveHeadPreload.LiveHeadPreloadPredictManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Zgm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class RunnableC910370Zgm implements Runnable {
    public static final RunnableC910370Zgm a = new RunnableC910370Zgm();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = C911390ZiQ.LIZ;
        C911390ZiQ.LIZ("LAI-LiveHeadPreloadPredictManager", "doReleaseStream tryPreloadTask");
        LiveHeadPreloadPredictManager.a.LIZIZ("timing_trigger");
    }
}
