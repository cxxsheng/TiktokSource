package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import com.bytedance.android.livesdk.gift.framework.base.TraceExclude;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class RefreshGiftList extends GiftRepoAction {

    @TraceExclude
    public final List<IGiftPage> giftPages;
    public final ReceiverType receiverType;
    public final long requestTime;
    public final int scene;

    public final List<IGiftPage> getGiftPages() {
        return this.giftPages;
    }

    public final ReceiverType getReceiverType() {
        return this.receiverType;
    }

    public final long getRequestTime() {
        return this.requestTime;
    }

    public final int getScene() {
        return this.scene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RefreshGiftList(List<? extends IGiftPage> giftPages, int i, ReceiverType receiverType, long j) {
        super("RefreshGiftList");
        Intrinsics.checkNotNullParameter(giftPages, "giftPages");
        Intrinsics.checkNotNullParameter(receiverType, "receiverType");
        this.giftPages = giftPages;
        this.scene = i;
        this.receiverType = receiverType;
        this.requestTime = j;
    }
}
