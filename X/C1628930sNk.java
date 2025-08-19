package X;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.plugins.RxJavaPlugins;

/* renamed from: X.0sNk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1628930sNk<T> extends Single<T> implements InterfaceC1358750lLy<T> {
    public final ObservableSource<T> a;
    public final long b;
    public final T c;

    @Override // X.InterfaceC1358750lLy
    public final Observable<T> LIZJ() {
        C1628670sNK c1628670sNK = new C1628670sNK(this.a, this.b, this.c, true);
        RxJavaPlugins.onAssembly(c1628670sNK);
        return c1628670sNK;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super T> singleObserver) {
        this.a.subscribe(new C1628940sNl(singleObserver, this.b, this.c));
    }

    public C1628930sNk(ObservableSource<T> observableSource, long j, T t2) {
        this.a = observableSource;
        this.b = j;
        this.c = t2;
    }
}
