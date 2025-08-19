package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

/* loaded from: classes27.dex */
public final class RefreshMostlyUsedTabPinTopStatus extends GiftRepoAction {
    public final int pagerPosition;
    public final int targetPinTopStrategy;

    public final int getPagerPosition() {
        return this.pagerPosition;
    }

    public final int getTargetPinTopStrategy() {
        return this.targetPinTopStrategy;
    }

    public RefreshMostlyUsedTabPinTopStatus(int i, int i2) {
        super("RefreshMostlyUsedTabPinTopStatus");
        this.targetPinTopStrategy = i;
        this.pagerPosition = i2;
    }
}
