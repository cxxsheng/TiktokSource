package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

/* loaded from: classes27.dex */
public final class ShowGroupView implements GiftPanelEffect {
    public final boolean isSearch;
    public final boolean visible;

    public final boolean getVisible() {
        return this.visible;
    }

    public final boolean isSearch() {
        return this.isSearch;
    }

    public ShowGroupView(boolean z, boolean z2) {
        this.visible = z;
        this.isSearch = z2;
    }
}
