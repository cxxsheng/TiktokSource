package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

/* loaded from: classes39.dex */
public final class OnGiftGroupComboFinish extends GiftUIAction {
    public final int position;

    public final int getPosition() {
        return this.position;
    }

    public OnGiftGroupComboFinish(int i) {
        super(true, "OnGroupComboFinish");
        this.position = i;
    }
}
