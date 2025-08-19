package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

/* loaded from: classes39.dex */
public final class StartScrollGiftRecycler extends GiftUIAction {
    public final int y;

    public final int getY() {
        return this.y;
    }

    public StartScrollGiftRecycler(int i) {
        super(true, "StartScrollGiftRecycler");
        this.y = i;
    }
}
