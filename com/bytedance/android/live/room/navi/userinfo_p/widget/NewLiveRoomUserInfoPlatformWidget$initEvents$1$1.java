package com.bytedance.android.live.room.navi.userinfo_p.widget;

import X.C1625106Hu;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes34.dex */
public final /* synthetic */ class NewLiveRoomUserInfoPlatformWidget$initEvents$1$1 extends FunctionReferenceImpl implements Function1<C1625106Hu, Unit> {
    public NewLiveRoomUserInfoPlatformWidget$initEvents$1$1(Object obj) {
        super(1, obj, NewLiveRoomUserInfoPlatformWidget.class, "onEvent", "onEvent(Lcom/bytedance/android/livesdk/chatroom/event/LandscapeRootViewChangeEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C1625106Hu c1625106Hu) {
        invoke2(c1625106Hu);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C1625106Hu c1625106Hu) {
        ((NewLiveRoomUserInfoPlatformWidget) this.receiver).onEvent(c1625106Hu);
    }
}
