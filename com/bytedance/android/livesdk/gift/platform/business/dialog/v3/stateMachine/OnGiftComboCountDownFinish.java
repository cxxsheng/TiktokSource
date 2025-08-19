package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

/* loaded from: classes39.dex */
public final class OnGiftComboCountDownFinish extends GiftUIAction {
    public final boolean isSearch;

    public final boolean isSearch() {
        return this.isSearch;
    }

    public OnGiftComboCountDownFinish() {
        this(false);
    }

    public OnGiftComboCountDownFinish(boolean z) {
        super(true, "OnGiftComboCountDownFinish");
        this.isSearch = z;
    }
}
