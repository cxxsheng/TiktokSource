package com.bytedance.android.live.broadcastgame.api.xplay;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LittleWindowStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LittleWindowStyle[] $VALUES;
    public static final LittleWindowStyle Large;
    public static final LittleWindowStyle Small;

    public static EnumEntries<LittleWindowStyle> getEntries() {
        return $ENTRIES;
    }

    public static LittleWindowStyle[] values() {
        return (LittleWindowStyle[]) $VALUES.clone();
    }

    static {
        LittleWindowStyle littleWindowStyle = new LittleWindowStyle("Large", 0);
        Large = littleWindowStyle;
        LittleWindowStyle littleWindowStyle2 = new LittleWindowStyle("Small", 1);
        Small = littleWindowStyle2;
        LittleWindowStyle[] littleWindowStyleArr = {littleWindowStyle, littleWindowStyle2};
        $VALUES = littleWindowStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(littleWindowStyleArr);
    }

    public static LittleWindowStyle valueOf(String str) {
        return (LittleWindowStyle) Enum.valueOf(LittleWindowStyle.class, str);
    }

    public LittleWindowStyle(String str, int i) {
    }
}
