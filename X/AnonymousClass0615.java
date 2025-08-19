package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0615, reason: invalid class name */
/* loaded from: classes34.dex */
public final class AnonymousClass0615 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AnonymousClass0614 a;
    public final /* synthetic */ InterfaceC316240CLb b;

    public AnonymousClass0615(AnonymousClass0614 anonymousClass0614, InterfaceC316240CLb interfaceC316240CLb) {
        this.a = anonymousClass0614;
        this.b = interfaceC316240CLb;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AnonymousClass0610 anonymousClass0610 = this.a.a;
        if (anonymousClass0610 != null) {
            anonymousClass0610.LLLF(new C20993716yq(this.b));
        }
    }
}
