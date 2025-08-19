package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

/* loaded from: classes39.dex */
public final class OnGuideItemClick extends GiftUIAction {
    public final int pageType;

    public final int getPageType() {
        return this.pageType;
    }

    public OnGuideItemClick(int i) {
        super(true, "OnGuideItemClick");
        this.pageType = i;
    }
}
