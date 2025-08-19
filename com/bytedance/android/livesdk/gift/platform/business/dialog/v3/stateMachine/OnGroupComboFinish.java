package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

/* loaded from: classes39.dex */
public final class OnGroupComboFinish extends GiftUIAction {
    public final int position;

    public final int getPosition() {
        return this.position;
    }

    public OnGroupComboFinish(int i) {
        super(true, "OnGroupComboFinish");
        this.position = i;
    }
}
