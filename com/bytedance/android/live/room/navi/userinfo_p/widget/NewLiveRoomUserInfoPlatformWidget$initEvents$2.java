package com.bytedance.android.live.room.navi.userinfo_p.widget;

import X.C01KG;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final /* synthetic */ class NewLiveRoomUserInfoPlatformWidget$initEvents$2 extends FunctionReferenceImpl implements Function1<C01KG, Unit> {
    public NewLiveRoomUserInfoPlatformWidget$initEvents$2(Object obj) {
        super(1, obj, NewLiveRoomUserInfoPlatformWidget.class, "onEvent", "onEvent(Lcom/bytedance/android/livesdk/chatroom/event/AnchorWidgetTranslationEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C01KG c01kg) {
        invoke2(c01kg);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C01KG p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((NewLiveRoomUserInfoPlatformWidget) this.receiver).onEvent(p0);
    }
}
