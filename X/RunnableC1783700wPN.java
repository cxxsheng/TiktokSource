package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0wPN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class RunnableC1783700wPN implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1783640wPH a;

    @Override // java.lang.Runnable
    public final void run() {
        CountDownTimerC1783650wPI countDownTimerC1783650wPI = this.a.LIZIZ;
        if (countDownTimerC1783650wPI != null) {
            countDownTimerC1783650wPI.cancel();
        }
    }

    public RunnableC1783700wPN(C1783640wPH c1783640wPH) {
        this.a = c1783640wPH;
    }
}
