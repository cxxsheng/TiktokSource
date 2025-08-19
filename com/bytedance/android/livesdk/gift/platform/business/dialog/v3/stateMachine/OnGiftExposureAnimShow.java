package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

/* loaded from: classes39.dex */
public final class OnGiftExposureAnimShow extends GiftUIAction {
    public final int itemPosition;
    public final int pagerPosition;

    public final int getItemPosition() {
        return this.itemPosition;
    }

    public final int getPagerPosition() {
        return this.pagerPosition;
    }

    public OnGiftExposureAnimShow(int i, int i2) {
        super(true, "OnGiftExposureAnimShowed");
        this.pagerPosition = i;
        this.itemPosition = i2;
    }
}
