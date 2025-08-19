package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import com.bytedance.android.livesdk.gift.framework.base.TraceExclude;

@TraceExclude
/* loaded from: classes39.dex */
public final class StartScrollGiftVerticalPanel extends GiftUIAction {
    public final int pagerPosition;

    public final int getPagerPosition() {
        return this.pagerPosition;
    }

    public StartScrollGiftVerticalPanel(int i) {
        super(true, "StartScrollGiftVerticalPanel");
        this.pagerPosition = i;
    }
}
