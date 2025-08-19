package com.bytedance.android.live.core.utils.rxutils.autodispose;

import X.AbstractC1629230sOE;
import X.C1630220sPp;
import X.C1630230sPq;
import X.InterfaceC1630820sQn;
import X.InterfaceC1631510sRu;
import com.bytedance.android.live.core.utils.rxutils.autodispose.AutoDisposableHelper;
import com.bytedance.android.live.core.utils.rxutils.autodispose.AutoSubscriptionHelper;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* loaded from: classes27.dex */
public final class AutoDisposingSubscriberImpl<T> extends AtomicInteger implements InterfaceC1630820sQn, Subscription, Disposable {
    public final InterfaceC1631510sRu<? super T> delegate;
    public final CompletableSource scope;
    public final AtomicReference<Subscription> mainSubscription = new AtomicReference<>();
    public final AtomicReference<Disposable> scopeDisposable = new AtomicReference<>();
    public final AtomicThrowable error = new AtomicThrowable();
    public final AtomicReference<Subscription> ref = new AtomicReference<>();
    public final AtomicLong requested = new AtomicLong();

    public InterfaceC1631510sRu<? super T> delegateSubscriber() {
        return this.delegate;
    }

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
        cancel();
    }

    @Override // org.reactivestreams.Subscription
    public void cancel() {
        AutoDisposableHelper.dispose(this.scopeDisposable);
        AutoSubscriptionHelper.cancel(this.mainSubscription);
    }

    @Override // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
        if (this.mainSubscription.get() == AutoSubscriptionHelper.CANCELLED) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1631510sRu
    public void onComplete() {
        if (!isDisposed()) {
            this.mainSubscription.lazySet(AutoSubscriptionHelper.CANCELLED);
            AutoDisposableHelper.dispose(this.scopeDisposable);
            InterfaceC1631510sRu<? super T> interfaceC1631510sRu = this.delegate;
            AtomicThrowable atomicThrowable = this.error;
            if (getAndIncrement() == 0) {
                Throwable thTerminate = atomicThrowable.terminate();
                if (thTerminate != null) {
                    interfaceC1631510sRu.onError(thTerminate);
                } else {
                    interfaceC1631510sRu.onComplete();
                }
            }
        }
    }

    @Override // org.reactivestreams.Subscription
    public void request(long j) {
        AutoSubscriptionHelper.deferredRequest(this.ref, this.requested, j);
    }

    @Override // X.InterfaceC1631510sRu
    public void onError(Throwable th) {
        if (!isDisposed()) {
            this.mainSubscription.lazySet(AutoSubscriptionHelper.CANCELLED);
            AutoDisposableHelper.dispose(this.scopeDisposable);
            InterfaceC1631510sRu<? super T> interfaceC1631510sRu = this.delegate;
            AtomicThrowable atomicThrowable = this.error;
            if (atomicThrowable.addThrowable(th)) {
                if (getAndIncrement() == 0) {
                    interfaceC1631510sRu.onError(atomicThrowable.terminate());
                    return;
                }
                return;
            }
            RxJavaPlugins.LIZJ(th);
        }
    }

    @Override // X.InterfaceC1631510sRu
    public void onNext(T t2) {
        if (!isDisposed()) {
            InterfaceC1631510sRu<? super T> interfaceC1631510sRu = this.delegate;
            AtomicThrowable atomicThrowable = this.error;
            if (get() == 0 && compareAndSet(0, 1)) {
                interfaceC1631510sRu.onNext(t2);
                if (decrementAndGet() != 0) {
                    Throwable thTerminate = atomicThrowable.terminate();
                    if (thTerminate != null) {
                        interfaceC1631510sRu.onError(thTerminate);
                    } else {
                        interfaceC1631510sRu.onComplete();
                    }
                    this.mainSubscription.lazySet(AutoSubscriptionHelper.CANCELLED);
                    AutoDisposableHelper.dispose(this.scopeDisposable);
                }
            }
        }
    }

    @Override // X.InterfaceC1630820sQn, X.InterfaceC1631510sRu
    public void onSubscribe(Subscription subscription) {
        AbstractC1629230sOE abstractC1629230sOE = new AbstractC1629230sOE() { // from class: X.0sRs
            @Override // X.InterfaceC1629260sOH
            public final void onComplete() {
                this.b.scopeDisposable.lazySet(AutoDisposableHelper.DISPOSED);
                AutoSubscriptionHelper.cancel(this.b.mainSubscription);
            }

            @Override // X.InterfaceC1629260sOH
            public final void onError(Throwable th) {
                this.b.scopeDisposable.lazySet(AutoDisposableHelper.DISPOSED);
                this.b.onError(th);
            }
        };
        if (C1630220sPp.LIZIZ(this.scopeDisposable, abstractC1629230sOE, AutoDisposingSubscriberImpl.class)) {
            this.delegate.onSubscribe(this);
            this.scope.subscribe(abstractC1629230sOE);
            AtomicReference<Subscription> atomicReference = this.mainSubscription;
            C1630230sPq.LIZ(subscription, "next is null");
            while (!atomicReference.compareAndSet(null, subscription)) {
                if (atomicReference.get() != null) {
                    subscription.cancel();
                    if (atomicReference.get() == AutoSubscriptionHelper.CANCELLED) {
                        return;
                    }
                    C1630220sPp.LIZ(AutoDisposingSubscriberImpl.class);
                    return;
                }
            }
            AutoSubscriptionHelper.deferredSetOnce(this.ref, this.requested, subscription);
        }
    }

    public AutoDisposingSubscriberImpl(CompletableSource completableSource, InterfaceC1631510sRu<? super T> interfaceC1631510sRu) {
        this.scope = completableSource;
        this.delegate = interfaceC1631510sRu;
    }
}
