package com.bytedance.android.ec.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ProductPriceInfoKt {
    public static final boolean isPriceValid(ProductPriceInfo productPriceInfo) {
        Intrinsics.checkNotNullParameter(productPriceInfo, "<this>");
        if (productPriceInfo.getMinPrice() != null && productPriceInfo.getMinPrice().longValue() > 0) {
            return true;
        }
        return false;
    }
}
