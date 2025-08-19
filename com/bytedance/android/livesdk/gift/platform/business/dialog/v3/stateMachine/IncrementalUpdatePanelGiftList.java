package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class IncrementalUpdatePanelGiftList extends GiftRepoAction {
    public final int pageType;
    public final ReceiverType receiverType;
    public final long topicId;

    public final int getPageType() {
        return this.pageType;
    }

    public final ReceiverType getReceiverType() {
        return this.receiverType;
    }

    public final long getTopicId() {
        return this.topicId;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IncrementalUpdatePanelGiftList(ReceiverType receiverType, int i, long j) {
        super("IncrementalUpdatePanelGiftList");
        Intrinsics.checkNotNullParameter(receiverType, "receiverType");
        this.receiverType = receiverType;
        this.pageType = i;
        this.topicId = j;
    }
}
