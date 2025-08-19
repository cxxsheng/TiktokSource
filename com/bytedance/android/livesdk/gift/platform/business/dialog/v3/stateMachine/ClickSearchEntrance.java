package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

/* loaded from: classes39.dex */
public final class ClickSearchEntrance extends GiftUIAction {
    public final boolean isCloseGiftDialog;
    public final boolean isNormalSearch;

    public final boolean isCloseGiftDialog() {
        return this.isCloseGiftDialog;
    }

    public final boolean isNormalSearch() {
        return this.isNormalSearch;
    }

    public ClickSearchEntrance(boolean z, boolean z2) {
        super(true, "ClickSearchEntrance");
        this.isNormalSearch = z;
        this.isCloseGiftDialog = z2;
    }
}
