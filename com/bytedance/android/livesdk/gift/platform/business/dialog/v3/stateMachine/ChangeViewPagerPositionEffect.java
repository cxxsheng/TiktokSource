package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import X.InterfaceC1479650oUy;
import kotlin.Deprecated;

@Deprecated(message = "GiftMVIVerticalListView 已经关联了 currentPagePosition 的状态，如果需要跳转，应当修改 currentPagePosition")
/* loaded from: classes39.dex */
public final class ChangeViewPagerPositionEffect implements InterfaceC1479650oUy {
    public final int pagerPosition;

    public final int getPagerPosition() {
        return this.pagerPosition;
    }

    public ChangeViewPagerPositionEffect(int i) {
        this.pagerPosition = i;
    }
}
