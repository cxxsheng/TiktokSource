package com.bytedance.android.ec.window.base.repository.vo;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class ProductRatio {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ProductRatio[] $VALUES;
    public static final ProductRatio FOURRATIONTHREE;
    public static final ProductRatio ONERATIOONE;
    public final String type;

    public static EnumEntries<ProductRatio> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static ProductRatio[] values() {
        return (ProductRatio[]) $VALUES.clone();
    }

    static {
        ProductRatio productRatio = new ProductRatio("ONERATIOONE", 0, "101");
        ONERATIOONE = productRatio;
        ProductRatio productRatio2 = new ProductRatio("FOURRATIONTHREE", 1, "102");
        FOURRATIONTHREE = productRatio2;
        ProductRatio[] productRatioArr = {productRatio, productRatio2};
        $VALUES = productRatioArr;
        $ENTRIES = EnumEntriesKt.enumEntries(productRatioArr);
    }

    public static ProductRatio valueOf(String str) {
        return (ProductRatio) Enum.valueOf(ProductRatio.class, str);
    }

    public ProductRatio(String str, int i, String str2) {
        this.type = str2;
    }
}
