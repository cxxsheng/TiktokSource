package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import X.C1647260srJ;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class UpdateCurrentReceiverList extends GiftRepoAction {
    public final List<C1647260srJ> currentReceivers;
    public final boolean triggerByReceiverPanel;

    public final List<C1647260srJ> getCurrentReceivers() {
        return this.currentReceivers;
    }

    public final boolean getTriggerByReceiverPanel() {
        return this.triggerByReceiverPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateCurrentReceiverList(List<C1647260srJ> currentReceivers, boolean z) {
        super("UpdateMultiSendReceiver");
        Intrinsics.checkNotNullParameter(currentReceivers, "currentReceivers");
        this.currentReceivers = currentReceivers;
        this.triggerByReceiverPanel = z;
    }
}
