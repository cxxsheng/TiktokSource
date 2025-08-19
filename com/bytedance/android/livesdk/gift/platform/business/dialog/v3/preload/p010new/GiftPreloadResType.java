package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.preload.p010new;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class GiftPreloadResType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GiftPreloadResType[] $VALUES;
    public static final GiftPreloadResType ANNIE_LYNX_MODEL;
    public static final GiftPreloadResType GIFT_EXTRA;
    public static final GiftPreloadResType GIFT_ICON;
    public static final GiftPreloadResType GIFT_PANEL_VIEW;
    public static final GiftPreloadResType ICON_ANIMATOR_URI;
    public static final GiftPreloadResType ITEM_LIST_DATA;

    public static EnumEntries<GiftPreloadResType> getEntries() {
        return $ENTRIES;
    }

    public static GiftPreloadResType[] values() {
        return (GiftPreloadResType[]) $VALUES.clone();
    }

    static {
        GiftPreloadResType giftPreloadResType = new GiftPreloadResType("ITEM_LIST_DATA", 0);
        ITEM_LIST_DATA = giftPreloadResType;
        GiftPreloadResType giftPreloadResType2 = new GiftPreloadResType("GIFT_ICON", 1);
        GIFT_ICON = giftPreloadResType2;
        GiftPreloadResType giftPreloadResType3 = new GiftPreloadResType("ICON_ANIMATOR_URI", 2);
        ICON_ANIMATOR_URI = giftPreloadResType3;
        GiftPreloadResType giftPreloadResType4 = new GiftPreloadResType("GIFT_PANEL_VIEW", 3);
        GIFT_PANEL_VIEW = giftPreloadResType4;
        GiftPreloadResType giftPreloadResType5 = new GiftPreloadResType("ANNIE_LYNX_MODEL", 4);
        ANNIE_LYNX_MODEL = giftPreloadResType5;
        GiftPreloadResType giftPreloadResType6 = new GiftPreloadResType("GIFT_EXTRA", 5);
        GIFT_EXTRA = giftPreloadResType6;
        GiftPreloadResType[] giftPreloadResTypeArr = {giftPreloadResType, giftPreloadResType2, giftPreloadResType3, giftPreloadResType4, giftPreloadResType5, giftPreloadResType6};
        $VALUES = giftPreloadResTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(giftPreloadResTypeArr);
    }

    public static GiftPreloadResType valueOf(String str) {
        return (GiftPreloadResType) Enum.valueOf(GiftPreloadResType.class, str);
    }

    public GiftPreloadResType(String str, int i) {
    }
}
