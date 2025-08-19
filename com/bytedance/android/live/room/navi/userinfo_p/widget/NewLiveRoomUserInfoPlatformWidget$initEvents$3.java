package com.bytedance.android.live.room.navi.userinfo_p.widget;

import com.bytedance.android.livesdk.chatroom.event.VrLandscapeEnterImmersedMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes34.dex */
public final /* synthetic */ class NewLiveRoomUserInfoPlatformWidget$initEvents$3 extends FunctionReferenceImpl implements Function1<VrLandscapeEnterImmersedMode, Unit> {
    public NewLiveRoomUserInfoPlatformWidget$initEvents$3(Object obj) {
        super(1, obj, NewLiveRoomUserInfoPlatformWidget.class, "onEvent", "onEvent(Lcom/bytedance/android/livesdk/chatroom/event/VrLandscapeEnterImmersedMode;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(VrLandscapeEnterImmersedMode vrLandscapeEnterImmersedMode) {
        invoke2(vrLandscapeEnterImmersedMode);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(VrLandscapeEnterImmersedMode vrLandscapeEnterImmersedMode) {
        ((NewLiveRoomUserInfoPlatformWidget) this.receiver).onEvent(vrLandscapeEnterImmersedMode);
    }
}
