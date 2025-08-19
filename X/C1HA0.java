package X;

/* renamed from: X.1HA0, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HA0 implements C1H48 {
    public final /* synthetic */ C2356191H5a a;
    public final /* synthetic */ C2357421H9t b;

    @Override // X.C1H48
    public final void call() {
        this.b.d.lock();
        try {
            if (this.b.b == this.a && this.b.c.decrementAndGet() == 0) {
                Object obj = this.b.a;
                if (obj instanceof InterfaceC2356081H4p) {
                    ((InterfaceC2356081H4p) obj).unsubscribe();
                }
                this.b.b.unsubscribe();
                this.b.b = new C2356191H5a();
            }
        } finally {
            this.b.d.unlock();
        }
    }

    public C1HA0(C2357421H9t c2357421H9t, C2356191H5a c2356191H5a) {
        this.b = c2357421H9t;
        this.a = c2356191H5a;
    }
}
