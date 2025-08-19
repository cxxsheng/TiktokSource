package X;

import Y.AUListenerS190S0100000_2;
import android.animation.ValueAnimator;
import android.view.View;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.05av, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class RunnableC1423405av implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AnonymousClass0967 a;

    public RunnableC1423405av(AnonymousClass0967 anonymousClass0967) {
        this.a = anonymousClass0967;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AnonymousClass0967 anonymousClass0967 = this.a;
        if (anonymousClass0967.A == 0) {
            anonymousClass0967.A = anonymousClass0967.getHeight();
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, this.a.A);
        valueAnimatorOfInt.setDuration(300L);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS190S0100000_2(this.a, 15));
        valueAnimatorOfInt.start();
        View view = this.a.B;
        if (view != null) {
            view.setVisibility(0);
        }
        this.a.LJJJJIZL("show_merchant_bar");
    }
}
