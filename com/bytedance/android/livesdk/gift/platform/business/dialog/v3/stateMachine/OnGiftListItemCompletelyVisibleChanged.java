package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import com.bytedance.android.livesdk.gift.framework.base.TraceExclude;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

@TraceExclude
/* loaded from: classes39.dex */
public final class OnGiftListItemCompletelyVisibleChanged extends GiftUIAction {
    public final IntRange currentShowRange;
    public final int pagerPosition;

    public final IntRange getCurrentShowRange() {
        return this.currentShowRange;
    }

    public final int getPagerPosition() {
        return this.pagerPosition;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnGiftListItemCompletelyVisibleChanged(int i, IntRange currentShowRange) {
        super(true, "OnGiftListItemCompletelyVisibleChanged");
        Intrinsics.checkNotNullParameter(currentShowRange, "currentShowRange");
        this.pagerPosition = i;
        this.currentShowRange = currentShowRange;
    }
}
