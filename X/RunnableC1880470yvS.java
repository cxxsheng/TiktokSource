package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0yvS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class RunnableC1880470yvS implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ boolean a;
    public final /* synthetic */ InterfaceC1880400yvL<Object> b;
    public final /* synthetic */ C1880420yvN<Object> c;
    public final /* synthetic */ boolean d;

    public RunnableC1880470yvS(boolean z, InterfaceC1880400yvL interfaceC1880400yvL, C1880420yvN c1880420yvN, boolean z2) {
        this.a = z;
        this.b = interfaceC1880400yvL;
        this.c = c1880420yvN;
        this.d = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a) {
            this.b.LIZIZ(this.c);
        } else if (this.d) {
            this.b.LJ(this.c);
        } else {
            this.b.LJFF(this.c);
        }
    }
}
