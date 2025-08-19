package com.bytedance.android.livesdk.chatroom.tetris.portrait;

import X.C1663406Wn;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes34.dex */
public /* synthetic */ class ClearScreenWaterTetris$onViewCreated$1 extends FunctionReferenceImpl implements Function1<C1663406Wn, Unit> {
    public ClearScreenWaterTetris$onViewCreated$1(Object obj) {
        super(1, obj, ClearScreenWaterTetris.class, "onEvent", "onEvent(Lcom/bytedance/android/livesdk/clearscreen/ZoomInEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C1663406Wn c1663406Wn) {
        invoke2(c1663406Wn);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C1663406Wn c1663406Wn) {
        ((ClearScreenWaterTetris) this.receiver).onEvent(c1663406Wn);
    }
}
