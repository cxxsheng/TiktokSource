package X;

/* renamed from: X.1H9Z, reason: invalid class name */
/* loaded from: classes48.dex */
public class C1H9Z implements C1H48 {
    public final InterfaceC2356841H7n a;
    public final C1H48 b;

    @Override // X.C1H48
    public final void call() {
        try {
            this.b.call();
        } finally {
            this.a.onCompleted();
        }
    }

    public C1H9Z(C1H48 c1h48, InterfaceC2356841H7n interfaceC2356841H7n) {
        this.b = c1h48;
        this.a = interfaceC2356841H7n;
    }
}
