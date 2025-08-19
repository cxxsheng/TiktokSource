package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0dp0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class RunnableC1069230dp0 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1069200dox a;

    @Override // java.lang.Runnable
    public final void run() {
        this.a.l.animate().scaleX(0.8f).scaleY(0.8f).setDuration(80L).withEndAction(new Runnable() { // from class: X.0dp1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.a.l.animate().scaleX(1.0f).scaleY(1.0f).setDuration(80L).start();
            }
        });
    }

    public RunnableC1069230dp0(C1069200dox c1069200dox) {
        this.a = c1069200dox;
    }
}
