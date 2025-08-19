package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import com.bytedance.android.live.base.model.user.IBaseUser;

/* loaded from: classes39.dex */
public final class ClickReceiverItem extends GiftUIAction {
    public final int position;
    public final IBaseUser receiver;

    public final int getPosition() {
        return this.position;
    }

    public final IBaseUser getReceiver() {
        return this.receiver;
    }

    public ClickReceiverItem(int i, IBaseUser iBaseUser) {
        super(true, "ClickReceiverItem");
        this.position = i;
        this.receiver = iBaseUser;
    }
}
