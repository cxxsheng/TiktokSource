package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0jbK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1291390jbK implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ InterfaceC1291400jbL<Object> a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ C1231910i3O c;

    public RunnableC1291390jbK(InterfaceC1291400jbL<Object> interfaceC1291400jbL, Object obj, C1231910i3O c1231910i3O) {
        this.a = interfaceC1291400jbL;
        this.b = obj;
        this.c = c1231910i3O;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC1291400jbL<Object> interfaceC1291400jbL = this.a;
        if (interfaceC1291400jbL != null) {
            interfaceC1291400jbL.LIZIZ(this.b, this.c);
        }
    }
}
