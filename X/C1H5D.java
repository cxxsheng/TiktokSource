package X;

import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* renamed from: X.1H5D, reason: invalid class name */
/* loaded from: classes48.dex */
public class C1H5D implements InterfaceC2355971H4e {
    public final /* synthetic */ InterfaceC2355971H4e a;
    public final /* synthetic */ C1H5C b;

    @Override // X.InterfaceC2355971H4e
    public final void request(final long j) {
        if (this.b.e != ThreadMethodProxy.currentThread()) {
            C1H5C c1h5c = this.b;
            if (c1h5c.b) {
                c1h5c.c.LIZIZ(new C1H48() { // from class: X.1H5E
                    @Override // X.C1H48
                    public final void call() {
                        this.b.a.request(j);
                    }
                });
                return;
            }
        }
        this.a.request(j);
    }

    public C1H5D(C1H5C c1h5c, InterfaceC2355971H4e interfaceC2355971H4e) {
        this.b = c1h5c;
        this.a = interfaceC2355971H4e;
    }
}
