package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import com.bytedance.android.livesdk.gift.framework.base.TraceExclude;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

@TraceExclude
/* loaded from: classes39.dex */
public final class OnGiftListItemVisibleChanged extends GiftUIAction {
    public final IntRange currentShowRange;
    public final boolean firstScroll;
    public final int pagerPosition;
    public final int topicPagerPosition;

    public final IntRange getCurrentShowRange() {
        return this.currentShowRange;
    }

    public final boolean getFirstScroll() {
        return this.firstScroll;
    }

    public final int getPagerPosition() {
        return this.pagerPosition;
    }

    public final int getTopicPagerPosition() {
        return this.topicPagerPosition;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnGiftListItemVisibleChanged(int i, IntRange currentShowRange, int i2, boolean z) {
        super(true, "OnGiftListItemVisibleChanged");
        Intrinsics.checkNotNullParameter(currentShowRange, "currentShowRange");
        this.pagerPosition = i;
        this.currentShowRange = currentShowRange;
        this.topicPagerPosition = i2;
        this.firstScroll = z;
    }
}
