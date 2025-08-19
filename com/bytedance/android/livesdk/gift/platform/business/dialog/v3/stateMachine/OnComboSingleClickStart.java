package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

/* loaded from: classes39.dex */
public final class OnComboSingleClickStart extends GiftUIAction {
    public final boolean isSearch;

    public final boolean isSearch() {
        return this.isSearch;
    }

    public OnComboSingleClickStart() {
        this(false);
    }

    public OnComboSingleClickStart(boolean z) {
        super(true, "OnComboSingleClickStart");
        this.isSearch = z;
    }
}
