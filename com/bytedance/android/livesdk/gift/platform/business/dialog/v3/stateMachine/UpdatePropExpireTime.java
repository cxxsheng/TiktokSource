package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

/* loaded from: classes39.dex */
public final class UpdatePropExpireTime extends GiftRepoAction {
    public final long intervalSecond;

    public final long getIntervalSecond() {
        return this.intervalSecond;
    }

    public UpdatePropExpireTime(long j) {
        super("UpdatePropExpireTime");
        this.intervalSecond = j;
    }
}
