package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import com.bytedance.android.livesdk.gift.model.IGiftBuffInfo;

/* loaded from: classes27.dex */
public final class UpdateSelectedBuffCard extends GiftRepoAction {
    public final IGiftBuffInfo selectedBuffCard;

    public final IGiftBuffInfo getSelectedBuffCard() {
        return this.selectedBuffCard;
    }

    public UpdateSelectedBuffCard(IGiftBuffInfo iGiftBuffInfo) {
        super("UpdateSelectedBuffCard");
        this.selectedBuffCard = iGiftBuffInfo;
    }
}
