package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

/* loaded from: classes27.dex */
public final class ChangeCurrentReceiverMode extends GiftRepoAction {
    public final boolean shouldShowGuestListPanel;

    public final boolean getShouldShowGuestListPanel() {
        return this.shouldShowGuestListPanel;
    }

    public ChangeCurrentReceiverMode(boolean z) {
        super("ChangeCurrentReceiverMode");
        this.shouldShowGuestListPanel = z;
    }
}
