package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0JMP, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JMP implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ C0JMJ b;

    @Override // java.lang.Runnable
    public final void run() {
        C0JMJ c0jmj = this.b;
        if (c0jmj.LIZ) {
            return;
        }
        c0jmj.LIZ = true;
        Runnable runnable = this.a;
        if (runnable != null) {
            runnable.run();
        }
    }

    public C0JMP(C0JMJ c0jmj, Runnable runnable) {
        this.b = c0jmj;
        this.a = runnable;
    }
}
