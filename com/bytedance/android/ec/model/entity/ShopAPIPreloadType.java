package com.bytedance.android.ec.model.entity;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class ShopAPIPreloadType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShopAPIPreloadType[] $VALUES;
    public static final ShopAPIPreloadType LAUNCH_AD_PRELOAD;
    public static final ShopAPIPreloadType NO_PRELOAD;
    public static final ShopAPIPreloadType OTHERS_HOMEPAGE_AI_PRELOAD;
    public final int value;

    public static EnumEntries<ShopAPIPreloadType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ShopAPIPreloadType[] values() {
        return (ShopAPIPreloadType[]) $VALUES.clone();
    }

    static {
        ShopAPIPreloadType shopAPIPreloadType = new ShopAPIPreloadType("NO_PRELOAD", 0, 0);
        NO_PRELOAD = shopAPIPreloadType;
        ShopAPIPreloadType shopAPIPreloadType2 = new ShopAPIPreloadType("OTHERS_HOMEPAGE_AI_PRELOAD", 1, 1);
        OTHERS_HOMEPAGE_AI_PRELOAD = shopAPIPreloadType2;
        ShopAPIPreloadType shopAPIPreloadType3 = new ShopAPIPreloadType("LAUNCH_AD_PRELOAD", 2, 2);
        LAUNCH_AD_PRELOAD = shopAPIPreloadType3;
        ShopAPIPreloadType[] shopAPIPreloadTypeArr = {shopAPIPreloadType, shopAPIPreloadType2, shopAPIPreloadType3};
        $VALUES = shopAPIPreloadTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(shopAPIPreloadTypeArr);
    }

    public static ShopAPIPreloadType valueOf(String str) {
        return (ShopAPIPreloadType) Enum.valueOf(ShopAPIPreloadType.class, str);
    }

    public ShopAPIPreloadType(String str, int i, int i2) {
        this.value = i2;
    }
}
