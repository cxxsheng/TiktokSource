package X;

import rx.Subscriber;

/* renamed from: X.1H41, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H41<T> extends Subscriber<T> implements C1H48 {
    public final Subscriber<? super T> a;
    public volatile boolean b;

    @Override // X.C1H48
    public final void call() {
        this.b = true;
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onCompleted() {
        try {
            this.a.onCompleted();
        } finally {
            unsubscribe();
        }
    }

    public C1H41(Subscriber<? super T> subscriber) {
        this.a = subscriber;
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onError(Throwable th) {
        try {
            this.a.onError(th);
        } finally {
            unsubscribe();
        }
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onNext(T t2) {
        if (this.b) {
            this.a.onNext(t2);
        }
    }
}
