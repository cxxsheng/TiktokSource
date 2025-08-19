package X;

import io.reactivex.internal.util.NotificationLite;

/* renamed from: X.0sTU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1632490sTU<T> extends AbstractC1630210sPo<T> {
    public volatile Object b;

    @Override // io.reactivex.Observer
    public final void onComplete() {
        this.b = NotificationLite.complete();
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        this.b = NotificationLite.error(th);
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) {
        NotificationLite.next(t2);
        this.b = t2;
    }

    public C1632490sTU(T t2) {
        NotificationLite.next(t2);
        this.b = t2;
    }
}
