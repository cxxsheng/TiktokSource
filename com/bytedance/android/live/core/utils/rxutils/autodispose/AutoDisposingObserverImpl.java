package com.bytedance.android.live.core.utils.rxutils.autodispose;

import X.AbstractC1629230sOE;
import X.C1630220sPp;
import com.bytedance.android.live.core.utils.rxutils.autodispose.AutoDisposableHelper;
import io.reactivex.CompletableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class AutoDisposingObserverImpl<T> extends AtomicInteger implements Observer, Disposable {
    public final Observer<? super T> delegate;
    public final CompletableSource scope;
    public final AtomicReference<Disposable> mainDisposable = new AtomicReference<>();
    public final AtomicReference<Disposable> scopeDisposable = new AtomicReference<>();
    public final AtomicThrowable error = new AtomicThrowable();

    public Observer<? super T> delegateObserver() {
        return this.delegate;
    }

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
        AutoDisposableHelper.dispose(this.scopeDisposable);
        AutoDisposableHelper.dispose(this.mainDisposable);
    }

    @Override // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
        if (this.mainDisposable.get() == AutoDisposableHelper.DISPOSED) {
            return true;
        }
        return false;
    }

    @Override // io.reactivex.Observer
    public void onComplete() {
        if (!isDisposed()) {
            this.mainDisposable.lazySet(AutoDisposableHelper.DISPOSED);
            AutoDisposableHelper.dispose(this.scopeDisposable);
            Observer<? super T> observer = this.delegate;
            AtomicThrowable atomicThrowable = this.error;
            if (getAndIncrement() == 0) {
                Throwable thTerminate = atomicThrowable.terminate();
                if (thTerminate != null) {
                    observer.onError(thTerminate);
                } else {
                    observer.onComplete();
                }
            }
        }
    }

    @Override // io.reactivex.Observer
    public void onError(Throwable th) {
        if (!isDisposed()) {
            this.mainDisposable.lazySet(AutoDisposableHelper.DISPOSED);
            AutoDisposableHelper.dispose(this.scopeDisposable);
            Observer<? super T> observer = this.delegate;
            AtomicThrowable atomicThrowable = this.error;
            if (atomicThrowable.addThrowable(th)) {
                if (getAndIncrement() == 0) {
                    observer.onError(atomicThrowable.terminate());
                    return;
                }
                return;
            }
            RxJavaPlugins.LIZJ(th);
        }
    }

    @Override // io.reactivex.Observer
    public void onNext(T t2) {
        if (!isDisposed()) {
            Observer<? super T> observer = this.delegate;
            AtomicThrowable atomicThrowable = this.error;
            if (get() == 0 && compareAndSet(0, 1)) {
                observer.onNext(t2);
                if (decrementAndGet() != 0) {
                    Throwable thTerminate = atomicThrowable.terminate();
                    if (thTerminate != null) {
                        observer.onError(thTerminate);
                    } else {
                        observer.onComplete();
                    }
                    this.mainDisposable.lazySet(AutoDisposableHelper.DISPOSED);
                    AutoDisposableHelper.dispose(this.scopeDisposable);
                }
            }
        }
    }

    @Override // io.reactivex.Observer
    public void onSubscribe(Disposable disposable) {
        AbstractC1629230sOE abstractC1629230sOE = new AbstractC1629230sOE() { // from class: X.0sRr
            @Override // X.InterfaceC1629260sOH
            public final void onComplete() {
                this.b.scopeDisposable.lazySet(AutoDisposableHelper.DISPOSED);
                AutoDisposableHelper.dispose(this.b.mainDisposable);
            }

            @Override // X.InterfaceC1629260sOH
            public final void onError(Throwable th) {
                this.b.scopeDisposable.lazySet(AutoDisposableHelper.DISPOSED);
                this.b.onError(th);
            }
        };
        if (C1630220sPp.LIZIZ(this.scopeDisposable, abstractC1629230sOE, AutoDisposingObserverImpl.class)) {
            this.delegate.onSubscribe(this);
            this.scope.subscribe(abstractC1629230sOE);
            C1630220sPp.LIZIZ(this.mainDisposable, disposable, AutoDisposingObserverImpl.class);
        }
    }

    public AutoDisposingObserverImpl(CompletableSource completableSource, Observer<? super T> observer) {
        this.scope = completableSource;
        this.delegate = observer;
    }
}
