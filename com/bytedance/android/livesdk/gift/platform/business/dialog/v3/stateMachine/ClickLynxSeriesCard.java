package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

/* loaded from: classes27.dex */
public final class ClickLynxSeriesCard extends GiftUIAction {
    public final long giftID;

    public final long getGiftID() {
        return this.giftID;
    }

    public ClickLynxSeriesCard(long j) {
        super(true, "ClickLynxSeriesCard");
        this.giftID = j;
    }
}
