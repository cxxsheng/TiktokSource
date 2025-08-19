package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class GiftPanelIconSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GiftPanelIconSource[] $VALUES;
    public static final GiftPanelIconSource BUFF_CARD;
    public static final GiftPanelIconSource DIY_CACHE;
    public static final GiftPanelIconSource DIY_CARD;
    public static final GiftPanelIconSource GIFT_LIST;

    public static EnumEntries<GiftPanelIconSource> getEntries() {
        return $ENTRIES;
    }

    public static GiftPanelIconSource[] values() {
        return (GiftPanelIconSource[]) $VALUES.clone();
    }

    static {
        GiftPanelIconSource giftPanelIconSource = new GiftPanelIconSource("GIFT_LIST", 0);
        GIFT_LIST = giftPanelIconSource;
        GiftPanelIconSource giftPanelIconSource2 = new GiftPanelIconSource("BUFF_CARD", 1);
        BUFF_CARD = giftPanelIconSource2;
        GiftPanelIconSource giftPanelIconSource3 = new GiftPanelIconSource("DIY_CARD", 2);
        DIY_CARD = giftPanelIconSource3;
        GiftPanelIconSource giftPanelIconSource4 = new GiftPanelIconSource("DIY_CACHE", 3);
        DIY_CACHE = giftPanelIconSource4;
        GiftPanelIconSource[] giftPanelIconSourceArr = {giftPanelIconSource, giftPanelIconSource2, giftPanelIconSource3, giftPanelIconSource4};
        $VALUES = giftPanelIconSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(giftPanelIconSourceArr);
    }

    public static GiftPanelIconSource valueOf(String str) {
        return (GiftPanelIconSource) Enum.valueOf(GiftPanelIconSource.class, str);
    }

    public GiftPanelIconSource(String str, int i) {
    }
}
