package X;

import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0sOO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1629330sOO extends Completable {
    public final CompletableSource[] a;
    public final Iterable<? extends CompletableSource> b;

    @Override // io.reactivex.Completable
    public final void subscribeActual(final InterfaceC1629260sOH interfaceC1629260sOH) throws Throwable {
        int length;
        CompletableSource[] completableSourceArr = this.a;
        if (completableSourceArr == null) {
            completableSourceArr = new CompletableSource[8];
            try {
                length = 0;
                for (CompletableSource completableSource : this.b) {
                    if (completableSource == null) {
                        EmptyDisposable.error(new NullPointerException("One of the sources is null"), interfaceC1629260sOH);
                        return;
                    }
                    if (length == completableSourceArr.length) {
                        CompletableSource[] completableSourceArr2 = new CompletableSource[(length >> 2) + length];
                        System.arraycopy(completableSourceArr, 0, completableSourceArr2, 0, length);
                        completableSourceArr = completableSourceArr2;
                    }
                    completableSourceArr[length] = completableSource;
                    length++;
                }
            } catch (Throwable th) {
                C19882812k3.LIZ(th);
                EmptyDisposable.error(th, interfaceC1629260sOH);
                return;
            }
        } else {
            length = completableSourceArr.length;
        }
        final CompositeDisposable compositeDisposable = new CompositeDisposable();
        interfaceC1629260sOH.onSubscribe(compositeDisposable);
        final AtomicBoolean atomicBoolean = new AtomicBoolean();
        for (int i = 0; i < length; i++) {
            CompletableSource completableSource2 = completableSourceArr[i];
            if (compositeDisposable.isDisposed()) {
                return;
            }
            if (completableSource2 == null) {
                Throwable nullPointerException = new NullPointerException("One of the sources is null");
                if (atomicBoolean.compareAndSet(false, true)) {
                    compositeDisposable.dispose();
                    interfaceC1629260sOH.onError(nullPointerException);
                    return;
                } else {
                    RxJavaPlugins.LIZJ(nullPointerException);
                    return;
                }
            }
            completableSource2.subscribe(new InterfaceC1629260sOH(interfaceC1629260sOH, compositeDisposable, atomicBoolean) { // from class: X.0sOP
                public final AtomicBoolean a;
                public final CompositeDisposable b;
                public final InterfaceC1629260sOH c;
                public Disposable d;

                @Override // X.InterfaceC1629260sOH
                public final void onComplete() {
                    if (this.a.compareAndSet(false, true)) {
                        this.b.delete(this.d);
                        this.b.dispose();
                        this.c.onComplete();
                    }
                }

                @Override // X.InterfaceC1629260sOH
                public final void onSubscribe(Disposable disposable) {
                    this.d = disposable;
                    this.b.add(disposable);
                }

                @Override // X.InterfaceC1629260sOH
                public final void onError(Throwable th2) {
                    if (this.a.compareAndSet(false, true)) {
                        this.b.delete(this.d);
                        this.b.dispose();
                        this.c.onError(th2);
                        return;
                    }
                    RxJavaPlugins.LIZJ(th2);
                }

                {
                    this.a = atomicBoolean;
                    this.b = compositeDisposable;
                    this.c = interfaceC1629260sOH;
                }
            });
        }
        if (length == 0) {
            interfaceC1629260sOH.onComplete();
        }
    }

    public C1629330sOO(CompletableSource[] completableSourceArr, Iterable<? extends CompletableSource> iterable) {
        this.a = completableSourceArr;
        this.b = iterable;
    }
}
