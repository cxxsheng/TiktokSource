package com.bytedance.android.livesdk.gift.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class GiftPreviewInfoKt {
    public static final boolean isLocked(GiftPreviewInfo giftPreviewInfo) {
        Intrinsics.checkNotNullParameter(giftPreviewInfo, "<this>");
        if (giftPreviewInfo.getLockStatus() != GiftPreviewInfo.LOCKED_GRAY && giftPreviewInfo.getLockStatus() != GiftPreviewInfo.LOCKED_NORMAL) {
            return false;
        }
        return true;
    }
}
