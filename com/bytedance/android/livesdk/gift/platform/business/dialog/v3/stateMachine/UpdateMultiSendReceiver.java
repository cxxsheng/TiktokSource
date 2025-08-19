package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import com.bytedance.android.live.base.model.user.IBaseUser;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class UpdateMultiSendReceiver extends GiftRepoAction {
    public final List<IBaseUser> currentReceivers;

    public final List<IBaseUser> getCurrentReceivers() {
        return this.currentReceivers;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public UpdateMultiSendReceiver(List<? extends IBaseUser> currentReceivers) {
        super("UpdateMultiSendReceiver");
        Intrinsics.checkNotNullParameter(currentReceivers, "currentReceivers");
        this.currentReceivers = currentReceivers;
    }
}
