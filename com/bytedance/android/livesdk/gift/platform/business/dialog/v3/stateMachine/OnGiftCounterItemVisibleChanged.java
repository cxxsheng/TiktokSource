package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import com.bytedance.android.livesdk.gift.framework.base.TraceExclude;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

@TraceExclude
/* loaded from: classes39.dex */
public final class OnGiftCounterItemVisibleChanged extends GiftUIAction {
    public final Map<Integer, IntRange> counterRangeMap;
    public final int pagerPosition;

    public final Map<Integer, IntRange> getCounterRangeMap() {
        return this.counterRangeMap;
    }

    public final int getPagerPosition() {
        return this.pagerPosition;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnGiftCounterItemVisibleChanged(int i, Map<Integer, IntRange> counterRangeMap) {
        super(true, "OnGiftCounterItemVisibleChanged");
        Intrinsics.checkNotNullParameter(counterRangeMap, "counterRangeMap");
        this.pagerPosition = i;
        this.counterRangeMap = counterRangeMap;
    }
}
