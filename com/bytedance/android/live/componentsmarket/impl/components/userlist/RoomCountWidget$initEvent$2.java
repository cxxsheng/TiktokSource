package com.bytedance.android.live.componentsmarket.impl.components.userlist;

import X.C1559205wp;
import X.C1689606cl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final /* synthetic */ class RoomCountWidget$initEvent$2 extends FunctionReferenceImpl implements Function1<C1559205wp, Unit> {
    public RoomCountWidget$initEvent$2(Object obj) {
        super(1, obj, C1689606cl.class, "onEvent", "onEvent(Lcom/bytedance/android/livesdk/chatroom/event/layerevent/LiveInputEventForTetris;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C1559205wp c1559205wp) {
        invoke2(c1559205wp);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C1559205wp p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((C1689606cl) this.receiver).onEvent(p0);
    }
}
