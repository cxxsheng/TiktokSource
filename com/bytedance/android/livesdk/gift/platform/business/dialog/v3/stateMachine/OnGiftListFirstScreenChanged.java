package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

/* loaded from: classes39.dex */
public final class OnGiftListFirstScreenChanged extends GiftUIAction {
    public final boolean isFirstScreen;
    public final int pagerPosition;

    public final int getPagerPosition() {
        return this.pagerPosition;
    }

    public final boolean isFirstScreen() {
        return this.isFirstScreen;
    }

    public OnGiftListFirstScreenChanged(int i, boolean z) {
        super(true, "OnGiftListFirstScreenChanged");
        this.pagerPosition = i;
        this.isFirstScreen = z;
    }
}
