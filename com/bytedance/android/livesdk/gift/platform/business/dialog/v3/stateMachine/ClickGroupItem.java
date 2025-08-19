package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

/* loaded from: classes39.dex */
public final class ClickGroupItem extends GiftUIAction {
    public final int position;

    public final int getPosition() {
        return this.position;
    }

    public ClickGroupItem(int i) {
        super(true, "ClickGroupItem");
        this.position = i;
    }
}
