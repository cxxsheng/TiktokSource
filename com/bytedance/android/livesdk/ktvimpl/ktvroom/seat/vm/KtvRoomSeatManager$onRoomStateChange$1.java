package com.bytedance.android.livesdk.ktvimpl.ktvroom.seat.vm;

import X.C312290C5w;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public /* synthetic */ class KtvRoomSeatManager$onRoomStateChange$1 extends FunctionReferenceImpl implements Function1<C312290C5w, Unit> {
    public KtvRoomSeatManager$onRoomStateChange$1(Object obj) {
        super(1, obj, KtvRoomSeatManager.class, "onSubSceneChange", "onSubSceneChange(Lcom/bytedance/android/livesdk/chatroom/viewmodel/SwitchSceneEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C312290C5w c312290C5w) {
        invoke2(c312290C5w);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C312290C5w p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((KtvRoomSeatManager) this.receiver).LIZJ(p0);
    }
}
