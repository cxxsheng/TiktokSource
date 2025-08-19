package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

/* loaded from: classes39.dex */
public final class ChangeViewPagerPosition extends GiftUIAction {
    public final int pagerPosition;

    public final int getPagerPosition() {
        return this.pagerPosition;
    }

    public ChangeViewPagerPosition(int i) {
        super(true, "ChangeViewPagerPosition");
        this.pagerPosition = i;
    }
}
