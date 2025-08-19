package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

/* loaded from: classes39.dex */
public final class ClickTabItem extends GiftUIAction {
    public final boolean isFromGuide;
    public final int pageType;
    public final int tabIndex;

    public final int getPageType() {
        return this.pageType;
    }

    public final int getTabIndex() {
        return this.tabIndex;
    }

    public final boolean isFromGuide() {
        return this.isFromGuide;
    }

    public ClickTabItem(int i, int i2, boolean z) {
        super(true, "ClickTabItem");
        this.tabIndex = i;
        this.pageType = i2;
        this.isFromGuide = z;
    }
}
