package com.bytedance.android.livesdk.chatroom.model.interact;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class LinkmicSubtitleStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LinkmicSubtitleStyle[] $VALUES;
    public static final LinkmicSubtitleStyle LONG;
    public static final LinkmicSubtitleStyle SHORT;
    public static final LinkmicSubtitleStyle UNKNOWN;

    public static EnumEntries<LinkmicSubtitleStyle> getEntries() {
        return $ENTRIES;
    }

    public static LinkmicSubtitleStyle[] values() {
        return (LinkmicSubtitleStyle[]) $VALUES.clone();
    }

    static {
        LinkmicSubtitleStyle linkmicSubtitleStyle = new LinkmicSubtitleStyle("UNKNOWN", 0);
        UNKNOWN = linkmicSubtitleStyle;
        LinkmicSubtitleStyle linkmicSubtitleStyle2 = new LinkmicSubtitleStyle("LONG", 1);
        LONG = linkmicSubtitleStyle2;
        LinkmicSubtitleStyle linkmicSubtitleStyle3 = new LinkmicSubtitleStyle("SHORT", 2);
        SHORT = linkmicSubtitleStyle3;
        LinkmicSubtitleStyle[] linkmicSubtitleStyleArr = {linkmicSubtitleStyle, linkmicSubtitleStyle2, linkmicSubtitleStyle3};
        $VALUES = linkmicSubtitleStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(linkmicSubtitleStyleArr);
    }

    public static LinkmicSubtitleStyle valueOf(String str) {
        return (LinkmicSubtitleStyle) Enum.valueOf(LinkmicSubtitleStyle.class, str);
    }

    public LinkmicSubtitleStyle(String str, int i) {
    }
}
