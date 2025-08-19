package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import com.bytedance.android.live.base.model.user.IBaseUser;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ChangeMultiSendReceiver extends GiftRepoAction {
    public final List<IBaseUser> users;

    public final List<IBaseUser> getUsers() {
        return this.users;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ChangeMultiSendReceiver(List<? extends IBaseUser> users) {
        super("ChangeMultiSendReceiver");
        Intrinsics.checkNotNullParameter(users, "users");
        this.users = users;
    }
}
