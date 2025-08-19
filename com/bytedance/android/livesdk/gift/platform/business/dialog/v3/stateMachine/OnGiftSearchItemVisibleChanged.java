package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* loaded from: classes39.dex */
public final class OnGiftSearchItemVisibleChanged extends GiftUIAction {
    public final IntRange currentShowRange;

    public final IntRange getCurrentShowRange() {
        return this.currentShowRange;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnGiftSearchItemVisibleChanged(IntRange currentShowRange) {
        super(true, "OnGiftSearchItemVisibleChanged");
        Intrinsics.checkNotNullParameter(currentShowRange, "currentShowRange");
        this.currentShowRange = currentShowRange;
    }
}
