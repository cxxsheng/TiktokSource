package com.bytedance.android.live.core.arch.mvvm;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS445S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class PropertyOwner<T> extends MutableProperty<T> implements Observer<T> {
    public final Function2<T, T, T> a;
    public final PublishSubject<T> b;
    public T c;

    public PropertyOwner() {
        throw null;
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        this.b.onComplete();
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.b.onError(p0);
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.b.onSubscribe(p0);
    }

    @Override // com.bytedance.android.live.core.arch.mvvm.Property
    public final T getValue() {
        return this.c;
    }

    public /* synthetic */ PropertyOwner(Object obj) {
        this(obj, AFLambdaS445S0000000_32.get$arr$(2));
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        LIZJ(t2);
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.b.subscribe(observer);
    }

    @Override // com.bytedance.android.live.core.arch.mvvm.MutableProperty
    public final void LIZJ(T input) {
        Intrinsics.checkNotNullParameter(input, "input");
        T tInvoke = this.a.invoke(this.c, input);
        if (tInvoke != null) {
            this.c = tInvoke;
            this.b.onNext(tInvoke);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PropertyOwner(T initialValue, Function2<? super T, ? super T, ? extends T> onChange) {
        Intrinsics.checkNotNullParameter(initialValue, "initialValue");
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        PublishSubject<T> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.a = onChange;
        this.b = publishSubjectCreate;
        this.c = initialValue;
    }
}
