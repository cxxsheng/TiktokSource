package com.bytedance.android.live.liveinteract.plantform.widgt.voicelink;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes52.dex */
public final /* synthetic */ class MultiLinkVoiceGuestContainerWidget$interceptCloseRoomByLinkmicOnlineFloatWindow$3 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public MultiLinkVoiceGuestContainerWidget$interceptCloseRoomByLinkmicOnlineFloatWindow$3(Object obj) {
        super(1, obj, MultiLinkVoiceGuestContainerWidget.class, "showLinkMicFloatWindow", "showLinkMicFloatWindow(Z)V", 0);
    }

    public final void invoke(boolean z) {
        ((MultiLinkVoiceGuestContainerWidget) this.receiver).uh(z);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }
}
