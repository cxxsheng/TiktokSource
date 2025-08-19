package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior;

import X.C1426830n7m;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public /* synthetic */ class ToolbarTransformWidgetBehavior$onLoad$1 extends FunctionReferenceImpl implements Function1<C1426830n7m, Unit> {
    public ToolbarTransformWidgetBehavior$onLoad$1(Object obj) {
        super(1, obj, ToolbarTransformWidgetBehavior.class, "onEvent", "onEvent(Lcom/bytedance/android/livesdk/event/TransformWidgetOperationEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C1426830n7m c1426830n7m) {
        invoke2(c1426830n7m);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C1426830n7m p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((ToolbarTransformWidgetBehavior) this.receiver).onEvent(p0);
    }
}
