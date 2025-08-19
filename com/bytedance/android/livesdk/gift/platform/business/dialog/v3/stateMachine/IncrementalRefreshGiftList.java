package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import X.C1643690slY;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class IncrementalRefreshGiftList extends GiftRepoAction {
    public final IGiftPage giftPage;
    public final C1643690slY pagingGiftListModel;
    public final ReceiverType receiverType;
    public final int scene;
    public final long topicId;

    public final IGiftPage getGiftPage() {
        return this.giftPage;
    }

    public final C1643690slY getPagingGiftListModel() {
        return this.pagingGiftListModel;
    }

    public final ReceiverType getReceiverType() {
        return this.receiverType;
    }

    public final int getScene() {
        return this.scene;
    }

    public final long getTopicId() {
        return this.topicId;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IncrementalRefreshGiftList(IGiftPage giftPage, int i, ReceiverType receiverType, C1643690slY c1643690slY, long j) {
        super("IncrementalRefreshGiftList");
        Intrinsics.checkNotNullParameter(giftPage, "giftPage");
        Intrinsics.checkNotNullParameter(receiverType, "receiverType");
        this.giftPage = giftPage;
        this.scene = i;
        this.receiverType = receiverType;
        this.pagingGiftListModel = c1643690slY;
        this.topicId = j;
    }
}
