package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import com.bytedance.android.livesdk.chatroom.event.LocateGiftInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class OnDialogFullyShowed extends GiftUIAction {
    public final LocateGiftInfo locateGiftInfo;

    public final LocateGiftInfo getLocateGiftInfo() {
        return this.locateGiftInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnDialogFullyShowed(LocateGiftInfo locateGiftInfo) {
        super(true, "OnDialogFullyShowed");
        Intrinsics.checkNotNullParameter(locateGiftInfo, "locateGiftInfo");
        this.locateGiftInfo = locateGiftInfo;
    }
}
