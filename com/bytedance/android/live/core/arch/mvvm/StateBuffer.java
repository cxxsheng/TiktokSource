package com.bytedance.android.live.core.arch.mvvm;

import X.AbstractC1637700sbt;
import X.C1637690sbs;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class StateBuffer<T> extends Observable<T> implements Observer<T> {
    public static final /* synthetic */ int d = 0;
    public Function1<? super T, Unit> a = AFLambdaS390S0000000_32.get$arr$(20);
    public final PublishSubject<T> b;
    public AbstractC1637700sbt<T> c;

    @Override // io.reactivex.Observer
    public final void onComplete() {
        this.b.onComplete();
    }

    public StateBuffer() {
        PublishSubject<T> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.b = publishSubjectCreate;
        this.c = new C1637690sbs();
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        this.b.onError(e);
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        this.c.LIZIZ(t2, new StateBuffer$sendState$1(this));
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable d2) {
        Intrinsics.checkNotNullParameter(d2, "d");
        this.b.onSubscribe(d2);
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.b.subscribe(observer);
    }

    public static final class Companion {
        public static StateBuffer LIZ(Function2 block) {
            Intrinsics.checkNotNullParameter(block, "block");
            StateBuffer stateBuffer = new StateBuffer();
            stateBuffer.a = new ALambdaS505S0200000_32(block, stateBuffer, 5);
            return stateBuffer;
        }
    }

    public final void LIZJ(AbstractC1637700sbt<T> strategy) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        AbstractC1637700sbt<T> abstractC1637700sbt = this.c;
        this.c = strategy;
        abstractC1637700sbt.LIZ(new StateBuffer$curStrategy$1(this));
    }
}
