package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0LmR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC557160LmR implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C561090Lsm a;
    public final /* synthetic */ C561140Lsr b;

    public RunnableC557160LmR(C561090Lsm c561090Lsm, C561140Lsr c561140Lsr) {
        this.a = c561090Lsm;
        this.b = c561140Lsr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC557150LmQ interfaceC557150LmQ = this.a.g;
        if (interfaceC557150LmQ != null) {
            interfaceC557150LmQ.U2(this.b);
        }
    }
}
