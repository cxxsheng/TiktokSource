package com.bytedance.android.live.revenue.platform.container.impl;

import io.reactivex.MaybeEmitter;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes27.dex */
public final /* synthetic */ class RpcMethodImpl$invoke$3$3 extends FunctionReferenceImpl implements Function0<Unit> {
    public RpcMethodImpl$invoke$3$3(Object obj) {
        super(0, obj, MaybeEmitter.class, "onComplete", "onComplete()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((MaybeEmitter) this.receiver).onComplete();
    }
}
