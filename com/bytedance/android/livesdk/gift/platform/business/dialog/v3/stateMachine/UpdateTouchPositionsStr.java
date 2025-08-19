package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class UpdateTouchPositionsStr extends GiftRepoAction {
    public final String touchPositionsStr;

    public final String getTouchPositionsStr() {
        return this.touchPositionsStr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateTouchPositionsStr(String touchPositionsStr) {
        super("UpdateTouchPositionsStr");
        Intrinsics.checkNotNullParameter(touchPositionsStr, "touchPositionsStr");
        this.touchPositionsStr = touchPositionsStr;
    }
}
