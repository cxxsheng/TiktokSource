package com.bytedance.android.livesdk.gift.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftTrayInfoKt {
    public static final Float getRealTraySlideRate(GiftTrayInfo giftTrayInfo) {
        Intrinsics.checkNotNullParameter(giftTrayInfo, "<this>");
        if (giftTrayInfo.getTraySlideRate() <= 0) {
            return Float.valueOf(1.0f);
        }
        return Float.valueOf(giftTrayInfo.getTraySlideRate() / 100.0f);
    }
}
