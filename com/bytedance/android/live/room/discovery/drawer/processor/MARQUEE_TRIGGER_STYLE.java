package com.bytedance.android.live.room.discovery.drawer.processor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class MARQUEE_TRIGGER_STYLE {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MARQUEE_TRIGGER_STYLE[] $VALUES;
    public static final MARQUEE_TRIGGER_STYLE CLIENT_AI_TRIGGER_STYLE;
    public static final MARQUEE_TRIGGER_STYLE OLD_TRIGGER_STYLE;

    public static EnumEntries<MARQUEE_TRIGGER_STYLE> getEntries() {
        return $ENTRIES;
    }

    public static MARQUEE_TRIGGER_STYLE[] values() {
        return (MARQUEE_TRIGGER_STYLE[]) $VALUES.clone();
    }

    static {
        MARQUEE_TRIGGER_STYLE marquee_trigger_style = new MARQUEE_TRIGGER_STYLE("OLD_TRIGGER_STYLE", 0);
        OLD_TRIGGER_STYLE = marquee_trigger_style;
        MARQUEE_TRIGGER_STYLE marquee_trigger_style2 = new MARQUEE_TRIGGER_STYLE("CLIENT_AI_TRIGGER_STYLE", 1);
        CLIENT_AI_TRIGGER_STYLE = marquee_trigger_style2;
        MARQUEE_TRIGGER_STYLE[] marquee_trigger_styleArr = {marquee_trigger_style, marquee_trigger_style2};
        $VALUES = marquee_trigger_styleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(marquee_trigger_styleArr);
    }

    public static MARQUEE_TRIGGER_STYLE valueOf(String str) {
        return (MARQUEE_TRIGGER_STYLE) Enum.valueOf(MARQUEE_TRIGGER_STYLE.class, str);
    }

    public MARQUEE_TRIGGER_STYLE(String str, int i) {
    }
}
