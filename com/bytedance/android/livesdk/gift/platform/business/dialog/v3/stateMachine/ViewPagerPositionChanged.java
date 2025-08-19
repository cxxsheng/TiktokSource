package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

/* loaded from: classes39.dex */
public final class ViewPagerPositionChanged extends GiftUIAction {
    public final int pagerPosition;

    public final int getPagerPosition() {
        return this.pagerPosition;
    }

    public ViewPagerPositionChanged(int i) {
        super(true, "ViewPagerChanged");
        this.pagerPosition = i;
    }
}
