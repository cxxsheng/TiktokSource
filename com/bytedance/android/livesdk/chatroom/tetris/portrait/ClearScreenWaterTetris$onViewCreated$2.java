package com.bytedance.android.livesdk.chatroom.tetris.portrait;

import X.C1139804Rd;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public /* synthetic */ class ClearScreenWaterTetris$onViewCreated$2 extends FunctionReferenceImpl implements Function1<C1139804Rd, Unit> {
    public ClearScreenWaterTetris$onViewCreated$2(Object obj) {
        super(1, obj, ClearScreenWaterTetris.class, "onFullEvent", "onFullEvent(Lcom/bytedance/android/livesdkapi/eventbus/HorizontalPlayEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C1139804Rd c1139804Rd) {
        invoke2(c1139804Rd);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C1139804Rd p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((ClearScreenWaterTetris) this.receiver).onFullEvent(p0);
    }
}
