package com.bytedance.android.live.room.discovery.drawer.processor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class MarqueeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MarqueeType[] $VALUES;
    public static final MarqueeType CLICK;
    public static final MarqueeType SHOW;
    public final String type;

    public static EnumEntries<MarqueeType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static MarqueeType[] values() {
        return (MarqueeType[]) $VALUES.clone();
    }

    static {
        MarqueeType marqueeType = new MarqueeType("SHOW", 0, "show");
        SHOW = marqueeType;
        MarqueeType marqueeType2 = new MarqueeType("CLICK", 1, "click");
        CLICK = marqueeType2;
        MarqueeType[] marqueeTypeArr = {marqueeType, marqueeType2};
        $VALUES = marqueeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(marqueeTypeArr);
    }

    public static MarqueeType valueOf(String str) {
        return (MarqueeType) Enum.valueOf(MarqueeType.class, str);
    }

    public MarqueeType(String str, int i, String str2) {
        this.type = str2;
    }
}
