package X;

import com.bytedance.android.shopping.infeed.weights.InFeedProductHeaderView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.15fa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class RunnableC20619515fa implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ InFeedProductHeaderView a;

    public RunnableC20619515fa(InFeedProductHeaderView inFeedProductHeaderView) {
        this.a = inFeedProductHeaderView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.f.LIZIZ();
        this.a.getProgressIndicator().setFillCurrent(false);
    }
}
