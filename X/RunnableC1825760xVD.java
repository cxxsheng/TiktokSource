package X;

import com.ss.android.ugc.aweme.sticker.view.internal.search.AbstractSearchViewContainer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0xVD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class RunnableC1825760xVD implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AbstractSearchViewContainer<Object> a;
    public final /* synthetic */ boolean b;

    public RunnableC1825760xVD(AbstractSearchViewContainer<Object> abstractSearchViewContainer, boolean z) {
        this.a = abstractSearchViewContainer;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.LJ().requestFocus();
        this.a.LJ().onWindowFocusChanged(true);
        this.a.LJ().setImeOptions(3);
        if (this.b) {
            C1365670lX8.LIZIZ(this.a.a, this.a.LJ());
            AbstractSearchViewContainer<Object> abstractSearchViewContainer = this.a;
            if (abstractSearchViewContainer.g.LJIILIIL.LIZ) {
                abstractSearchViewContainer.K = true;
                abstractSearchViewContainer.F.setValue(Boolean.TRUE);
            }
        }
    }
}
