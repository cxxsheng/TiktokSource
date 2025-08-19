package X;

import rx.Subscriber;

/* renamed from: X.1H6W, reason: invalid class name */
/* loaded from: classes48.dex */
public abstract class C1H6W<T, R> extends C1H6U<T, R> {
    public boolean e;

    @Override // X.C1H6U, rx.Subscriber, X.InterfaceC2355561H2p
    public final void onCompleted() {
        if (this.e) {
            return;
        }
        this.e = true;
        super.onCompleted();
    }

    public C1H6W(Subscriber<? super R> subscriber) {
        super(subscriber);
    }

    @Override // X.C1H6U, rx.Subscriber, X.InterfaceC2355561H2p
    public final void onError(Throwable th) {
        if (!this.e) {
            this.e = true;
            super.onError(th);
        } else {
            C2356161H4x.LIZ(th);
        }
    }
}
