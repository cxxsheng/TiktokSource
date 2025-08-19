package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

/* loaded from: classes39.dex */
public final class ChangeGiftMostlyUsedStatus extends GiftUIAction {
    public final long giftId;
    public final int operateAction;
    public final int pageType;

    public final long getGiftId() {
        return this.giftId;
    }

    public final int getOperateAction() {
        return this.operateAction;
    }

    public final int getPageType() {
        return this.pageType;
    }

    public ChangeGiftMostlyUsedStatus(long j, int i, int i2) {
        super(true, "ChangeGiftMostlyUsedStatus");
        this.giftId = j;
        this.pageType = i;
        this.operateAction = i2;
    }
}
