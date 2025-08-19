package X;

import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1Gtc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class RunnableC2350931Gtc implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C2350921Gtb a;

    public RunnableC2350931Gtc(C2350921Gtb c2350921Gtb) {
        this.a = c2350921Gtb;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IPlayerManager iPlayerManager = this.a.LIZ;
        if (iPlayerManager != null) {
            iPlayerManager.LJLJLJ();
        }
    }
}
