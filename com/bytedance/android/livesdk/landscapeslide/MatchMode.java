package com.bytedance.android.livesdk.landscapeslide;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class MatchMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MatchMode[] $VALUES;
    public static final MatchMode EQUALS;
    public static final MatchMode REGEX;

    public static EnumEntries<MatchMode> getEntries() {
        return $ENTRIES;
    }

    public static MatchMode[] values() {
        return (MatchMode[]) $VALUES.clone();
    }

    static {
        MatchMode matchMode = new MatchMode("REGEX", 0);
        REGEX = matchMode;
        MatchMode matchMode2 = new MatchMode("EQUALS", 1);
        EQUALS = matchMode2;
        MatchMode[] matchModeArr = {matchMode, matchMode2};
        $VALUES = matchModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(matchModeArr);
    }

    public static MatchMode valueOf(String str) {
        return (MatchMode) Enum.valueOf(MatchMode.class, str);
    }

    public MatchMode(String str, int i) {
    }
}
