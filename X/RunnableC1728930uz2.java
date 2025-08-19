package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0uz2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class RunnableC1728930uz2 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ViewOnTouchListenerC1728920uz1 a;

    public RunnableC1728930uz2(ViewOnTouchListenerC1728920uz1 viewOnTouchListenerC1728920uz1) {
        this.a = viewOnTouchListenerC1728920uz1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewOnTouchListenerC1728920uz1 viewOnTouchListenerC1728920uz1 = this.a;
        if (!viewOnTouchListenerC1728920uz1.j) {
            viewOnTouchListenerC1728920uz1.a.performClick();
        }
    }
}
