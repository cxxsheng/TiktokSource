package X;

/* renamed from: X.1H4K, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H4K<T> implements InterfaceC2355561H2p<T> {
    public final C1H4I<? super T> a;
    public final C1H4I<? super Throwable> b;
    public final C1H48 c;

    @Override // X.InterfaceC2355561H2p
    public final void onCompleted() {
        this.c.call();
    }

    @Override // X.InterfaceC2355561H2p
    public final void onError(Throwable th) {
        this.b.call(th);
    }

    @Override // X.InterfaceC2355561H2p
    public final void onNext(T t2) {
        this.a.call(t2);
    }

    public C1H4K(C1H4I<? super T> c1h4i, C1H4I<? super Throwable> c1h4i2, C1H48 c1h48) {
        this.a = c1h4i;
        this.b = c1h4i2;
        this.c = c1h48;
    }
}
