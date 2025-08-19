package X;

import io.reactivex.CompletableSource;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;

/* renamed from: X.0sPw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1630290sPw<T> extends Single<T> {
    public final SingleSource<T> a;
    public final CompletableSource b;

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super T> singleObserver) {
        this.a.subscribe(new C1630280sPv(this.b, singleObserver));
    }

    public C1630290sPw(Single single, CompletableSource completableSource) {
        this.a = single;
        this.b = completableSource;
    }
}
