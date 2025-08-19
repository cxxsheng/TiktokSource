package X;

import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.functions.Predicate;

/* renamed from: X.0sRL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1631160sRL extends Completable {
    public final CompletableSource a;
    public final Predicate<? super Throwable> b;

    @Override // io.reactivex.Completable
    public final void subscribeActual(final InterfaceC1629260sOH interfaceC1629260sOH) {
        this.a.subscribe(new InterfaceC1629260sOH(interfaceC1629260sOH) { // from class: X.0sRM
            public final InterfaceC1629260sOH a;

            @Override // X.InterfaceC1629260sOH
            public final void onComplete() {
                this.a.onComplete();
            }

            @Override // X.InterfaceC1629260sOH
            public final void onSubscribe(Disposable disposable) {
                this.a.onSubscribe(disposable);
            }

            @Override // X.InterfaceC1629260sOH
            public final void onError(Throwable th) throws Throwable {
                try {
                    if (this.b.b.test(th)) {
                        this.a.onComplete();
                    } else {
                        this.a.onError(th);
                    }
                } catch (Throwable th2) {
                    C19882812k3.LIZ(th2);
                    this.a.onError(new CompositeException(th, th2));
                }
            }

            {
                this.a = interfaceC1629260sOH;
            }
        });
    }

    public C1631160sRL(CompletableSource completableSource, Predicate<? super Throwable> predicate) {
        this.a = completableSource;
        this.b = predicate;
    }
}
