package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0SCr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractRunnableC721740SCr implements Runnable {
    public CallbackRunnable _d_p;
    public final InterfaceC721760SCt a;

    public Object LIZ() {
        return null;
    }

    public abstract void LIZIZ();

    public AbstractRunnableC721740SCr() {
        this(null);
    }

    @Override // java.lang.Runnable
    public final void run() {
        System.currentTimeMillis();
        LIZIZ();
        InterfaceC721760SCt interfaceC721760SCt = this.a;
        if (interfaceC721760SCt != null) {
            interfaceC721760SCt.LIZ(this);
        }
    }

    public AbstractRunnableC721740SCr(InterfaceC721760SCt interfaceC721760SCt) {
        this.a = interfaceC721760SCt;
    }
}
