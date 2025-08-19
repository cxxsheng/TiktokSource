package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class GiftTopicShowFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GiftTopicShowFrom[] $VALUES;
    public final String from;
    public static final GiftTopicShowFrom DEFAULT_SHOW = new GiftTopicShowFrom("DEFAULT_SHOW", 0, "default_show");
    public static final GiftTopicShowFrom CLICK_UNFOLD = new GiftTopicShowFrom("CLICK_UNFOLD", 1, "click_unfold");
    public static final GiftTopicShowFrom SLIDE_UNFOLD = new GiftTopicShowFrom("SLIDE_UNFOLD", 2, "slide_unfold");
    public static final GiftTopicShowFrom DISCOVER_TAB_GUIDE = new GiftTopicShowFrom("DISCOVER_TAB_GUIDE", 3, "discover_tab");
    public static final GiftTopicShowFrom UNKNOWN = new GiftTopicShowFrom("UNKNOWN", 4, "unknown");

    public static final /* synthetic */ GiftTopicShowFrom[] $values() {
        return new GiftTopicShowFrom[]{DEFAULT_SHOW, CLICK_UNFOLD, SLIDE_UNFOLD, DISCOVER_TAB_GUIDE, UNKNOWN};
    }

    public static EnumEntries<GiftTopicShowFrom> getEntries() {
        return $ENTRIES;
    }

    public final String getFrom() {
        return this.from;
    }

    public static GiftTopicShowFrom[] values() {
        return (GiftTopicShowFrom[]) $VALUES.clone();
    }

    static {
        GiftTopicShowFrom[] giftTopicShowFromArr$values = $values();
        $VALUES = giftTopicShowFromArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(giftTopicShowFromArr$values);
    }

    public static GiftTopicShowFrom valueOf(String str) {
        return (GiftTopicShowFrom) Enum.valueOf(GiftTopicShowFrom.class, str);
    }

    public GiftTopicShowFrom(String str, int i, String str2) {
        this.from = str2;
    }
}
