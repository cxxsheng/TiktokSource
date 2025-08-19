package com.bytedance.android.live.liveinteract.videotalk;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes52.dex */
public /* synthetic */ class MultiLinkVideoTalkRoomGuestWidget$interceptCloseRoomByLinkmicOnlineFloatWindow$5 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public MultiLinkVideoTalkRoomGuestWidget$interceptCloseRoomByLinkmicOnlineFloatWindow$5(Object obj) {
        super(1, obj, MultiLinkVideoTalkRoomGuestWidget.class, "showLinkMicFloatWindow", "showLinkMicFloatWindow(Z)V", 0);
    }

    public final void invoke(boolean z) {
        ((MultiLinkVideoTalkRoomGuestWidget) this.receiver).Pm(z);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }
}
