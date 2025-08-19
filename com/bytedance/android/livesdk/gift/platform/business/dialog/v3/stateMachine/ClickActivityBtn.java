package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ClickActivityBtn extends GiftUIAction {
    public final String currentTabName;

    public final String getCurrentTabName() {
        return this.currentTabName;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClickActivityBtn(String currentTabName) {
        super(true, "ClickActivityButton");
        Intrinsics.checkNotNullParameter(currentTabName, "currentTabName");
        this.currentTabName = currentTabName;
    }
}
