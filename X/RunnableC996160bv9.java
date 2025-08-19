package X;

import com.bytedance.locallife.aweme.groupon.guesslike.view.component.BaseComponentView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.0bv9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class RunnableC996160bv9 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ BaseComponentView<C992170boi> a;

    public RunnableC996160bv9(BaseComponentView<C992170boi> baseComponentView) {
        this.a = baseComponentView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BaseComponentView<C992170boi> baseComponentView = this.a;
        if (baseComponentView.getContentHeight() != baseComponentView.getMeasuredHeight()) {
            if (!this.a.isInLayout()) {
                this.a.requestLayout();
            } else {
                final BaseComponentView<C992170boi> baseComponentView2 = this.a;
                TimonTransmit.android_view_View_post(baseComponentView2, new Runnable() { // from class: X.0bvL
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        baseComponentView2.forceLayout();
                        baseComponentView2.requestLayout();
                    }
                });
            }
        }
    }
}
