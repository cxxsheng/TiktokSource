package com.bytedance.android.live.broadcastgame.opengame.runtime;

import X.AbstractC1465510o8A;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final /* synthetic */ class OpenApiSupportPluginRuntime$startPluginInternal$1 extends FunctionReferenceImpl implements Function1<AbstractC1465510o8A, Unit> {
    public OpenApiSupportPluginRuntime$startPluginInternal$1(Object obj) {
        super(1, obj, OpenApiSupportPluginRuntime.class, "onEventEnter", "onEventEnter(Lcom/bytedance/android/live/broadcastgame/opengame/runtime/LivePluginState$Event;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AbstractC1465510o8A abstractC1465510o8A) {
        invoke2(abstractC1465510o8A);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(AbstractC1465510o8A p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((OpenApiSupportPluginRuntime) this.receiver).onEventEnter(p0);
    }
}
