package X;

import io.reactivex.Maybe;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.plugins.RxJavaPlugins;

/* renamed from: X.0sOQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1629350sOQ<T> extends Maybe<T> implements InterfaceC1358750lLy<T> {
    public final ObservableSource<T> a;
    public final long b;

    @Override // X.InterfaceC1358750lLy
    public final Observable<T> LIZJ() {
        C1628670sNK c1628670sNK = new C1628670sNK(this.a, this.b, null, false);
        RxJavaPlugins.onAssembly(c1628670sNK);
        return c1628670sNK;
    }

    @Override // io.reactivex.Maybe
    public final void LJIILJJIL(InterfaceC1629370sOS<? super T> interfaceC1629370sOS) {
        this.a.subscribe(new C1629360sOR(interfaceC1629370sOS, this.b));
    }

    public C1629350sOQ(ObservableSource<T> observableSource, long j) {
        this.a = observableSource;
        this.b = j;
    }
}
