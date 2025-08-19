package X;

import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.functions.Consumer;

/* renamed from: X.0sRJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1631140sRJ extends Completable {
    public final CompletableSource a;
    public final Consumer<? super Throwable> b;

    @Override // io.reactivex.Completable
    public final void subscribeActual(final InterfaceC1629260sOH interfaceC1629260sOH) {
        this.a.subscribe(new InterfaceC1629260sOH(interfaceC1629260sOH) { // from class: X.0sRK
            public final InterfaceC1629260sOH a;

            @Override // X.InterfaceC1629260sOH
            public final void onComplete() throws Throwable {
                try {
                    this.b.b.accept(null);
                    this.a.onComplete();
                } catch (Throwable th) {
                    C19882812k3.LIZ(th);
                    this.a.onError(th);
                }
            }

            @Override // X.InterfaceC1629260sOH
            public final void onSubscribe(Disposable disposable) {
                this.a.onSubscribe(disposable);
            }

            @Override // X.InterfaceC1629260sOH
            public final void onError(Throwable th) throws Throwable {
                try {
                    this.b.b.accept(th);
                } catch (Throwable th2) {
                    C19882812k3.LIZ(th2);
                    th = new CompositeException(th, th2);
                }
                this.a.onError(th);
            }

            {
                this.a = interfaceC1629260sOH;
            }
        });
    }

    public C1631140sRJ(CompletableSource completableSource, Consumer<? super Throwable> consumer) {
        this.a = completableSource;
        this.b = consumer;
    }
}
