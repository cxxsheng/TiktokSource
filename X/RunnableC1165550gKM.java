package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0gKM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class RunnableC1165550gKM implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1165870gKs a;

    @Override // java.lang.Runnable
    public final void run() {
        C1165870gKs c1165870gKs = this.a;
        c1165870gKs.sendRequest(c1165870gKs.i);
    }

    public RunnableC1165550gKM(C1165870gKs c1165870gKs) {
        this.a = c1165870gKs;
    }
}
