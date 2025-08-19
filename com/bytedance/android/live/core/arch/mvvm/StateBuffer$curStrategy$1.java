package com.bytedance.android.live.core.arch.mvvm;

import io.reactivex.Observer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final /* synthetic */ class StateBuffer$curStrategy$1 extends FunctionReferenceImpl implements Function1<Object, Unit> {
    public StateBuffer$curStrategy$1(Object obj) {
        super(1, obj, StateBuffer.class, "processState", "processState(Ljava/lang/Object;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
        invoke2(obj);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Object p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        StateBuffer stateBuffer = (StateBuffer) this.receiver;
        stateBuffer.a.invoke(p0);
        Observer observer = stateBuffer.b;
        Intrinsics.checkNotNull(p0);
        observer.onNext(p0);
    }
}
