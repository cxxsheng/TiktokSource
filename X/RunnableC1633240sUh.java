package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0sUh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class RunnableC1633240sUh implements Runnable {
    public CallbackRunnable _d_p;
    public final InterfaceC1633250sUi a;
    public final long b;

    @Override // java.lang.Runnable
    public final void run() {
        this.a.onTimeout(this.b);
    }

    public RunnableC1633240sUh(long j, InterfaceC1633250sUi interfaceC1633250sUi) {
        this.b = j;
        this.a = interfaceC1633250sUi;
    }
}
