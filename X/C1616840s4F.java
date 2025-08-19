package X;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s4F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1616840s4F<T> extends AbstractC1616850s4G<T> implements Observer<T> {
    public final T a;
    public final Function2<T, T, T> b;
    public final PublishSubject<T> c;
    public T d;

    @Override // io.reactivex.Observer
    public final void onComplete() {
        this.c.onComplete();
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.c.onError(p0);
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.c.onSubscribe(p0);
    }

    @Override // X.AbstractC1616860s4H
    public final T getValue() {
        return this.d;
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        LIZJ(t2);
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.c.subscribe(observer);
    }

    public final void LIZJ(T input) {
        Intrinsics.checkNotNullParameter(input, "input");
        T tInvoke = this.b.invoke(this.d, input);
        if (tInvoke != null) {
            this.d = tInvoke;
            this.c.onNext(tInvoke);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1616840s4F(T initialValue, Function2<? super T, ? super T, ? extends T> onChange) {
        Intrinsics.checkNotNullParameter(initialValue, "initialValue");
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        PublishSubject<T> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create()");
        this.a = initialValue;
        this.b = onChange;
        this.c = publishSubjectCreate;
        this.d = initialValue;
    }
}
