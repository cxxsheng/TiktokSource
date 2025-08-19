package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

/* loaded from: classes39.dex */
public final class ClickBuffCard extends GiftUIAction {
    public final int position;

    public final int getPosition() {
        return this.position;
    }

    public ClickBuffCard(int i) {
        super(true, "ClickBuffCard");
        this.position = i;
    }
}
