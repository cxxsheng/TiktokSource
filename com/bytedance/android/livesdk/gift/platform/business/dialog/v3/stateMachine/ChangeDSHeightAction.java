package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

/* loaded from: classes39.dex */
public final class ChangeDSHeightAction extends GiftUIAction {
    public final int height;

    public final int getHeight() {
        return this.height;
    }

    public ChangeDSHeightAction(int i) {
        super(true, "ChangeDSHeightAction");
        this.height = i;
    }
}
