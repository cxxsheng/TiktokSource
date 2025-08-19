package X;

import Y.AUListenerS190S0100000_2;
import android.animation.ValueAnimator;
import android.view.View;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.05aw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class RunnableC1423505aw implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AnonymousClass0957 a;

    public RunnableC1423505aw(AnonymousClass0957 anonymousClass0957) {
        this.a = anonymousClass0957;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AnonymousClass0957 anonymousClass0957 = this.a;
        if (anonymousClass0957.A == 0) {
            anonymousClass0957.A = anonymousClass0957.getHeight();
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, this.a.A);
        valueAnimatorOfInt.setDuration(300L);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS190S0100000_2(this.a, 31));
        valueAnimatorOfInt.start();
        View view = this.a.B;
        if (view != null) {
            view.setVisibility(0);
        }
        this.a.LJJJJZI("show_merchant_bar");
    }
}
