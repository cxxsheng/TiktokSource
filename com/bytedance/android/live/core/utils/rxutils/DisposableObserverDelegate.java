package com.bytedance.android.live.core.utils.rxutils;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes27.dex */
public final class DisposableObserverDelegate<T> extends AtomicReference<Disposable> implements Observer<T>, Disposable {
    public final Function0<Unit> doOnDispose;
    public final Observer<T> downstream;

    @Override // io.reactivex.Observer
    public void onComplete() {
        this.downstream.onComplete();
    }

    @Override // io.reactivex.Observer
    public void onError(Throwable p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.downstream.onError(p0);
    }

    @Override // io.reactivex.Observer
    public void onNext(T p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.downstream.onNext(p0);
    }

    /* renamed from: com.bytedance.android.live.core.utils.rxutils.DisposableObserverDelegate$1, reason: invalid class name */
    /* loaded from: classes50.dex */
    public static final class AnonymousClass1 extends Lambda implements Function0<Unit> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            return Unit.INSTANCE;
        }
    }

    @Override // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
        if (get() == DisposableHelper.DISPOSED) {
            return true;
        }
        return false;
    }

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
        Disposable andSet;
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (get() != disposableHelper && (andSet = getAndSet(disposableHelper)) != disposableHelper) {
            if (andSet != null) {
                andSet.dispose();
            }
            this.doOnDispose.invoke();
        }
    }

    @Override // io.reactivex.Observer
    public void onSubscribe(Disposable d) {
        Intrinsics.checkNotNullParameter(d, "d");
        if (!compareAndSet(null, d)) {
            d.dispose();
        } else {
            this.downstream.onSubscribe(d);
        }
    }

    public DisposableObserverDelegate(Observer<T> downstream, Function0<Unit> doOnDispose) {
        Intrinsics.checkNotNullParameter(downstream, "downstream");
        Intrinsics.checkNotNullParameter(doOnDispose, "doOnDispose");
        this.downstream = downstream;
        this.doOnDispose = doOnDispose;
    }
}
