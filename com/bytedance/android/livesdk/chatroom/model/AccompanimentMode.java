package com.bytedance.android.livesdk.chatroom.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class AccompanimentMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AccompanimentMode[] $VALUES;
    public static final AccompanimentMode CENTRALIZATION;
    public static final AccompanimentMode MAIN_SINGER;
    public static final AccompanimentMode UNKNOWN;
    public final int value;

    public static EnumEntries<AccompanimentMode> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AccompanimentMode[] values() {
        return (AccompanimentMode[]) $VALUES.clone();
    }

    static {
        AccompanimentMode accompanimentMode = new AccompanimentMode("UNKNOWN", 0, 0);
        UNKNOWN = accompanimentMode;
        AccompanimentMode accompanimentMode2 = new AccompanimentMode("MAIN_SINGER", 1, 0);
        MAIN_SINGER = accompanimentMode2;
        AccompanimentMode accompanimentMode3 = new AccompanimentMode("CENTRALIZATION", 2, 1);
        CENTRALIZATION = accompanimentMode3;
        AccompanimentMode[] accompanimentModeArr = {accompanimentMode, accompanimentMode2, accompanimentMode3};
        $VALUES = accompanimentModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(accompanimentModeArr);
    }

    public static AccompanimentMode valueOf(String str) {
        return (AccompanimentMode) Enum.valueOf(AccompanimentMode.class, str);
    }

    public AccompanimentMode(String str, int i, int i2) {
        this.value = i2;
    }
}
