package X;

import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.homepage.tab.top.PadMultiTabsContainer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1BVh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class RunnableC2210141BVh implements Runnable {
    public CallbackRunnable _d_p;
    public boolean a;
    public final /* synthetic */ PadMultiTabsContainer b;

    @Override // java.lang.Runnable
    public final void run() {
        PadMultiTabsContainer padMultiTabsContainer = this.b;
        if (padMultiTabsContainer.LJIIJJI >= 0) {
            padMultiTabsContainer.LJIIL().LJIILJJIL(this.b.LJIIJJI, true);
        }
        this.a = false;
    }

    public RunnableC2210141BVh(PadMultiTabsContainer padMultiTabsContainer) {
        this.b = padMultiTabsContainer;
    }

    public final void LIZ(boolean z) {
        if (this.a) {
            QmiHandler.removeCallbacks2(PadMultiTabsContainer.LJJIIJ, this);
        }
        if (z) {
            PadMultiTabsContainer padMultiTabsContainer = this.b;
            if (padMultiTabsContainer.LJIIJJI >= 0) {
                padMultiTabsContainer.LJIIL().LJIILJJIL(this.b.LJIIJJI, true);
            }
            this.a = false;
            return;
        }
        this.a = true;
        PadMultiTabsContainer.LJJIIJ.postDelayed(this, 20L);
    }
}
