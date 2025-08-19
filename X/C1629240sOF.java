package X;

import io.reactivex.Completable;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.plugins.RxJavaPlugins;

/* renamed from: X.0sOF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1629240sOF<T> extends Completable implements InterfaceC1358750lLy<T> {
    public final ObservableSource<T> a;

    @Override // X.InterfaceC1358750lLy
    public final Observable<T> LIZJ() {
        C1628550sN8 c1628550sN8 = new C1628550sN8(this.a);
        RxJavaPlugins.onAssembly(c1628550sN8);
        return c1628550sN8;
    }

    public C1629240sOF(ObservableSource<T> observableSource) {
        this.a = observableSource;
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(InterfaceC1629260sOH interfaceC1629260sOH) {
        this.a.subscribe(new C1629250sOG(interfaceC1629260sOH));
    }
}
