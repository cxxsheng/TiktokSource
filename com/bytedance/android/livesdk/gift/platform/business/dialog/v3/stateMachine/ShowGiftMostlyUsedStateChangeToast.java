package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

/* loaded from: classes39.dex */
public final class ShowGiftMostlyUsedStateChangeToast implements GiftPanelEffect {
    public final boolean isMostlyUsed;

    public final boolean isMostlyUsed() {
        return this.isMostlyUsed;
    }

    public ShowGiftMostlyUsedStateChangeToast(boolean z) {
        this.isMostlyUsed = z;
    }
}
