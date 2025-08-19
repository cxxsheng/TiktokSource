package X;

import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.PSTopContainer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.PriorityQueue;

/* renamed from: X.0rZJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class RunnableC1597660rZJ implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ PSTopContainer a;

    public RunnableC1597660rZJ(PSTopContainer pSTopContainer) {
        this.a = pSTopContainer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1597680rZL c1597680rZL = (C1597680rZL) ((PriorityQueue) this.a.LJIIJJI.getValue()).poll();
        if (c1597680rZL != null) {
            this.a.LJIJJLI(c1597680rZL);
        }
    }
}
