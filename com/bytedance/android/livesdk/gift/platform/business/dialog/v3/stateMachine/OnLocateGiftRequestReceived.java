package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import com.bytedance.android.livesdk.chatroom.event.LocateGiftInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class OnLocateGiftRequestReceived extends GiftUIAction {
    public final LocateGiftInfo locateGiftInfo;
    public final int source;

    public final LocateGiftInfo getLocateGiftInfo() {
        return this.locateGiftInfo;
    }

    public final int getSource() {
        return this.source;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnLocateGiftRequestReceived(LocateGiftInfo locateGiftInfo, int i) {
        super(true, "OnLocateGiftRequestReceived");
        Intrinsics.checkNotNullParameter(locateGiftInfo, "locateGiftInfo");
        this.locateGiftInfo = locateGiftInfo;
        this.source = i;
    }
}
