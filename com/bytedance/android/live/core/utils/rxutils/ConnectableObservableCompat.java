package com.bytedance.android.live.core.utils.rxutils;

import X.C624702Pa;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ConnectableObservableCompat<T> extends Observable<T> {
    public final Observable<T> a;

    public final Disposable connect() {
        Object objLIZIZ = C624702Pa.LIZIZ(this.a, "connect", new Object[0]);
        Intrinsics.checkNotNullExpressionValue(objLIZIZ, "callMethodOrThrow(...)");
        return (Disposable) objLIZIZ;
    }

    public ConnectableObservableCompat(Observable<T> impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        this.a = impl;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        C624702Pa.LIZIZ(this.a, "subscribeActual", observer);
    }
}
