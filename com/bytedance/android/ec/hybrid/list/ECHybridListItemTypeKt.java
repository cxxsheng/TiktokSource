package com.bytedance.android.ec.hybrid.list;

import kotlin.ranges.IntRange;

/* loaded from: classes7.dex */
public final class ECHybridListItemTypeKt {
    public static final IntRange LIZ = new IntRange(50000, 51000);

    public static final boolean isShopLynxCardType(Integer num) {
        IntRange intRange = LIZ;
        if (num != null && intRange.contains(num.intValue())) {
            return true;
        }
        return false;
    }
}
