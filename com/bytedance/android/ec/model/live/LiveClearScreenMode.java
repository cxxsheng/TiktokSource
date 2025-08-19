package com.bytedance.android.ec.model.live;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class LiveClearScreenMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveClearScreenMode[] $VALUES;
    public static final LiveClearScreenMode CLEAR_SCREEN_MODE_FULL;
    public static final LiveClearScreenMode CLEAR_SCREEN_MODE_HALF;
    public static final LiveClearScreenMode CLEAR_SCREEN_MODE_NONE;

    public static EnumEntries<LiveClearScreenMode> getEntries() {
        return $ENTRIES;
    }

    public static LiveClearScreenMode[] values() {
        return (LiveClearScreenMode[]) $VALUES.clone();
    }

    static {
        LiveClearScreenMode liveClearScreenMode = new LiveClearScreenMode("CLEAR_SCREEN_MODE_NONE", 0);
        CLEAR_SCREEN_MODE_NONE = liveClearScreenMode;
        LiveClearScreenMode liveClearScreenMode2 = new LiveClearScreenMode("CLEAR_SCREEN_MODE_HALF", 1);
        CLEAR_SCREEN_MODE_HALF = liveClearScreenMode2;
        LiveClearScreenMode liveClearScreenMode3 = new LiveClearScreenMode("CLEAR_SCREEN_MODE_FULL", 2);
        CLEAR_SCREEN_MODE_FULL = liveClearScreenMode3;
        LiveClearScreenMode[] liveClearScreenModeArr = {liveClearScreenMode, liveClearScreenMode2, liveClearScreenMode3};
        $VALUES = liveClearScreenModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveClearScreenModeArr);
    }

    public static LiveClearScreenMode valueOf(String str) {
        return (LiveClearScreenMode) Enum.valueOf(LiveClearScreenMode.class, str);
    }

    public LiveClearScreenMode(String str, int i) {
    }
}
