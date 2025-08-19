package com.bytedance.android.live.componentsmarket.impl.components.userlist;

import X.C06EV;
import X.C1689606cl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final /* synthetic */ class RoomCountWidget$initEvent$1 extends FunctionReferenceImpl implements Function1<C06EV, Unit> {
    public RoomCountWidget$initEvent$1(Object obj) {
        super(1, obj, C1689606cl.class, "onEvent", "onEvent(Lcom/bytedance/android/livesdk/chatroom/event/layerevent/HideTitleLayoutEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C06EV c06ev) {
        invoke2(c06ev);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C06EV p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((C1689606cl) this.receiver).onEvent(p0);
    }
}
