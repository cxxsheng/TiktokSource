package X;

import com.bytedance.android.xr.business.chat.view.XrCoordinatorLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0xZk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class RunnableC1828570xZk implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ XrCoordinatorLayout a;

    public RunnableC1828570xZk(XrCoordinatorLayout xrCoordinatorLayout) {
        this.a = xrCoordinatorLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.getScrollView().setLeftContainerWidth(this.a.getScrollView().getLeftContainer().getWidth());
        this.a.getScrollView().setRiginContainerX(this.a.getScrollView().getLeftContainerWidth() - this.a.getBackButtonWidth());
    }
}
