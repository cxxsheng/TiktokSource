package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

/* loaded from: classes39.dex */
public final class ClickDIYCard extends GiftUIAction {
    public final int position;

    public final int getPosition() {
        return this.position;
    }

    public ClickDIYCard(int i) {
        super(true, "ClickDIYCard");
        this.position = i;
    }
}
