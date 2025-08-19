package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

/* loaded from: classes39.dex */
public final class ClickGroupMostlyUsedItem extends GiftUIAction {
    public final boolean isCurMostlyUsed;

    public final boolean isCurMostlyUsed() {
        return this.isCurMostlyUsed;
    }

    public ClickGroupMostlyUsedItem(boolean z) {
        super(true, "ClickGroupMostlyUsedItem");
        this.isCurMostlyUsed = z;
    }
}
