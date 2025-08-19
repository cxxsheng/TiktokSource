package com.bytedance.android.live.revenue.platform.container.impl;

import io.reactivex.MaybeEmitter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final /* synthetic */ class RpcMethodImpl$invoke$3$2 extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
    public RpcMethodImpl$invoke$3$2(Object obj) {
        super(1, obj, MaybeEmitter.class, "onError", "onError(Ljava/lang/Throwable;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
        invoke2(th);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Throwable p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((MaybeEmitter) this.receiver).onError(p0);
    }
}
