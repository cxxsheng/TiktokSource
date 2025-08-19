package com.bytedance.android.live.revlink.link.biz.doublecomponent;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class DoubleRoomStateComponent$attach$3 extends FunctionReferenceImpl implements Function0<Unit> {
    public DoubleRoomStateComponent$attach$3(Object obj) {
        super(0, obj, DoubleRoomStateComponent.class, "onPause", "onPause()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        DoubleRoomStateComponent doubleRoomStateComponent = (DoubleRoomStateComponent) this.receiver;
        if (!doubleRoomStateComponent.a.getCommonService().LJIIIIZZ()) {
            doubleRoomStateComponent.e.LLIIJI(false, "");
            if (!doubleRoomStateComponent.d.g) {
                DoubleRoomStateComponent.LIZ(doubleRoomStateComponent, false, doubleRoomStateComponent.a.Gc1());
            }
        }
    }
}
