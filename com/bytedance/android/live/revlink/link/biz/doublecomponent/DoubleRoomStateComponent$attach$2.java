package com.bytedance.android.live.revlink.link.biz.doublecomponent;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class DoubleRoomStateComponent$attach$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public DoubleRoomStateComponent$attach$2(Object obj) {
        super(0, obj, DoubleRoomStateComponent.class, "onResume", "onResume()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        DoubleRoomStateComponent doubleRoomStateComponent = (DoubleRoomStateComponent) this.receiver;
        doubleRoomStateComponent.e.LLIIJI(true, "");
        doubleRoomStateComponent.e.LJII(false);
        DoubleRoomStateComponent.LIZ(doubleRoomStateComponent, true, doubleRoomStateComponent.a.Gc1());
    }
}
