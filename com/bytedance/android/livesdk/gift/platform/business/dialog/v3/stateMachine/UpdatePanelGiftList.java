package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class UpdatePanelGiftList extends GiftRepoAction {
    public final ReceiverType receiverType;

    public final ReceiverType getReceiverType() {
        return this.receiverType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdatePanelGiftList(ReceiverType receiverType) {
        super("RefreshGiftList");
        Intrinsics.checkNotNullParameter(receiverType, "receiverType");
        this.receiverType = receiverType;
    }
}
