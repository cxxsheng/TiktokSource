package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0i40, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1232290i40 implements Runnable {
    public static volatile RunnableC1232290i40 b;
    public CallbackRunnable _d_p;
    public Runnable a;

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable = this.a;
        this.a = null;
        if (runnable != null) {
            runnable.run();
        }
        if (b != null) {
            synchronized (RunnableC1232290i40.class) {
                b = null;
            }
        }
    }

    public RunnableC1232290i40(RunnableC1232960i55 runnableC1232960i55) {
        this.a = runnableC1232960i55;
    }
}
