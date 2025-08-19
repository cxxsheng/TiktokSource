package X;

import android.animation.ObjectAnimator;
import android.view.View;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.03bC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class RunnableC915503bC implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ View a;

    public RunnableC915503bC(View view) {
        this.a = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.setVisibility(0);
        this.a.setAlpha(0.0f);
        ObjectAnimator.ofFloat(this.a, "alpha", 0.0f, 1.0f).setDuration(430L).start();
    }
}
