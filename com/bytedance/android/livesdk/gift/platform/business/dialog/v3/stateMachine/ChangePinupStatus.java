package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

/* loaded from: classes39.dex */
public final class ChangePinupStatus extends GiftUIAction {
    public final int pagerPosition;
    public final int targetPinStrategy;

    public final int getPagerPosition() {
        return this.pagerPosition;
    }

    public final int getTargetPinStrategy() {
        return this.targetPinStrategy;
    }

    public ChangePinupStatus(int i, int i2) {
        super(true, "ChangePinupStatus");
        this.targetPinStrategy = i;
        this.pagerPosition = i2;
    }
}
