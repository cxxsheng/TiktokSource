package X;

import com.bytedance.android.shopping.deepfeed.weights.DeepFeedProductHeaderView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.15fZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class RunnableC20619415fZ implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ DeepFeedProductHeaderView a;

    public RunnableC20619415fZ(DeepFeedProductHeaderView deepFeedProductHeaderView) {
        this.a = deepFeedProductHeaderView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.e.LIZIZ();
        this.a.getProgressIndicator().setFillCurrent(false);
    }
}
