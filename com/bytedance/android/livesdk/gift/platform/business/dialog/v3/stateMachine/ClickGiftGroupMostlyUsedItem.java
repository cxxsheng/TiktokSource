package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

/* loaded from: classes39.dex */
public final class ClickGiftGroupMostlyUsedItem extends GiftUIAction {
    public final boolean isCurMostlyUsed;

    public final boolean isCurMostlyUsed() {
        return this.isCurMostlyUsed;
    }

    public ClickGiftGroupMostlyUsedItem(boolean z) {
        super(true, "ClickGroupMostlyUsedItem");
        this.isCurMostlyUsed = z;
    }
}
