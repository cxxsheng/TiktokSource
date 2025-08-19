package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

/* loaded from: classes27.dex */
public final class SendGiftSuccess implements GiftPanelEffect {
    public final long giftId;
    public final long sendCount;

    public final long getGiftId() {
        return this.giftId;
    }

    public final long getSendCount() {
        return this.sendCount;
    }

    public SendGiftSuccess(long j, long j2) {
        this.giftId = j;
        this.sendCount = j2;
    }
}
