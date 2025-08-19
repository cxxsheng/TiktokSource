package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

/* loaded from: classes39.dex */
public final class RefreshGiftMostlyUsedStatus extends GiftRepoAction {
    public final long giftId;
    public final int operateAction;
    public final int originPageType;
    public final boolean success;

    public final long getGiftId() {
        return this.giftId;
    }

    public final int getOperateAction() {
        return this.operateAction;
    }

    public final int getOriginPageType() {
        return this.originPageType;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public RefreshGiftMostlyUsedStatus(long j, int i, int i2, boolean z) {
        super("RefreshGiftMostlyUsedStatus");
        this.giftId = j;
        this.operateAction = i;
        this.originPageType = i2;
        this.success = z;
    }
}
