package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import com.bytedance.android.live.base.model.user.IBaseUser;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ChangeReceiver extends GiftRepoAction {
    public final IBaseUser preUser;
    public final IBaseUser user;

    public final IBaseUser getPreUser() {
        return this.preUser;
    }

    public final IBaseUser getUser() {
        return this.user;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChangeReceiver(IBaseUser user, IBaseUser preUser) {
        super("ChangeReceiver");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(preUser, "preUser");
        this.user = user;
        this.preUser = preUser;
    }
}
