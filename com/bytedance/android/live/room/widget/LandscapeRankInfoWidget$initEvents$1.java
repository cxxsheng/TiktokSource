package com.bytedance.android.live.room.widget;

import com.bytedance.android.livesdk.chatroom.event.VrLandscapeEnterImmersedMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes34.dex */
public final /* synthetic */ class LandscapeRankInfoWidget$initEvents$1 extends FunctionReferenceImpl implements Function1<VrLandscapeEnterImmersedMode, Unit> {
    public LandscapeRankInfoWidget$initEvents$1(Object obj) {
        super(1, obj, LandscapeRankInfoWidget.class, "onEvent", "onEvent(Lcom/bytedance/android/livesdk/chatroom/event/VrLandscapeEnterImmersedMode;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(VrLandscapeEnterImmersedMode vrLandscapeEnterImmersedMode) {
        invoke2(vrLandscapeEnterImmersedMode);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(VrLandscapeEnterImmersedMode vrLandscapeEnterImmersedMode) {
        ((LandscapeRankInfoWidget) this.receiver).onEvent(vrLandscapeEnterImmersedMode);
    }
}
