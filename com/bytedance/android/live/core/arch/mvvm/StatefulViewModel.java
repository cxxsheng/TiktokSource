package com.bytedance.android.live.core.arch.mvvm;

import X.AbstractC1627990sME;
import X.InterfaceC1628000sMF;
import Y.AConsumerS119S0100000_32;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public abstract class StatefulViewModel<D, S> extends AbstractC1627990sME<D> {
    public S a;
    public final BehaviorSubject<S> b;

    public final void Zk1(S value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.a = value;
        this.b.onNext(value);
    }

    public StatefulViewModel(S initialState) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        this.a = initialState;
        BehaviorSubject<S> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(initialState);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        this.b = behaviorSubjectCreateDefault;
    }

    public final Disposable al1(InterfaceC1628000sMF<D> view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Disposable disposableSubscribe = this.b.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(view, this, 6), 9));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }
}
