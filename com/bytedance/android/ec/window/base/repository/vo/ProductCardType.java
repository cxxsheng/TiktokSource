package com.bytedance.android.ec.window.base.repository.vo;

import X.C609290NoK;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class ProductCardType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ProductCardType[] $VALUES;
    public static final ProductCardType CROSS_SHOP_GOTO_DETAIL;
    public static final ProductCardType CROSS_SHOP_GOTO_SHOP;
    public static final C609290NoK Companion;
    public static final ProductCardType GOODS_LIST;
    public static final ProductCardType GUESS_YOU_LIKE;
    public static final ProductCardType UNKNOW;
    public final int type;

    public static EnumEntries<ProductCardType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static ProductCardType[] values() {
        return (ProductCardType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0NoK] */
    static {
        ProductCardType productCardType = new ProductCardType("UNKNOW", 0, -1);
        UNKNOW = productCardType;
        ProductCardType productCardType2 = new ProductCardType("GOODS_LIST", 1, 0);
        GOODS_LIST = productCardType2;
        ProductCardType productCardType3 = new ProductCardType("GUESS_YOU_LIKE", 2, 1);
        GUESS_YOU_LIKE = productCardType3;
        ProductCardType productCardType4 = new ProductCardType("CROSS_SHOP_GOTO_SHOP", 3, 2);
        CROSS_SHOP_GOTO_SHOP = productCardType4;
        ProductCardType productCardType5 = new ProductCardType("CROSS_SHOP_GOTO_DETAIL", 4, 3);
        CROSS_SHOP_GOTO_DETAIL = productCardType5;
        ProductCardType[] productCardTypeArr = {productCardType, productCardType2, productCardType3, productCardType4, productCardType5};
        $VALUES = productCardTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(productCardTypeArr);
        Companion = new Object() { // from class: X.0NoK
        };
    }

    public static ProductCardType valueOf(String str) {
        return (ProductCardType) Enum.valueOf(ProductCardType.class, str);
    }

    public ProductCardType(String str, int i, int i2) {
        this.type = i2;
    }
}
