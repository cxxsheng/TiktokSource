package com.bytedance.android.livehostapi.business.castscreen.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class LiveCastLiveScreenMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveCastLiveScreenMode[] $VALUES;
    public static final LiveCastLiveScreenMode FULL_SCREEN;
    public static final LiveCastLiveScreenMode LANDSCAPE_SCREEN;
    public static final LiveCastLiveScreenMode PORTRAIT_SCREEN;

    public static EnumEntries<LiveCastLiveScreenMode> getEntries() {
        return $ENTRIES;
    }

    public static LiveCastLiveScreenMode[] values() {
        return (LiveCastLiveScreenMode[]) $VALUES.clone();
    }

    static {
        LiveCastLiveScreenMode liveCastLiveScreenMode = new LiveCastLiveScreenMode("PORTRAIT_SCREEN", 0);
        PORTRAIT_SCREEN = liveCastLiveScreenMode;
        LiveCastLiveScreenMode liveCastLiveScreenMode2 = new LiveCastLiveScreenMode("LANDSCAPE_SCREEN", 1);
        LANDSCAPE_SCREEN = liveCastLiveScreenMode2;
        LiveCastLiveScreenMode liveCastLiveScreenMode3 = new LiveCastLiveScreenMode("FULL_SCREEN", 2);
        FULL_SCREEN = liveCastLiveScreenMode3;
        LiveCastLiveScreenMode[] liveCastLiveScreenModeArr = {liveCastLiveScreenMode, liveCastLiveScreenMode2, liveCastLiveScreenMode3};
        $VALUES = liveCastLiveScreenModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveCastLiveScreenModeArr);
    }

    public static LiveCastLiveScreenMode valueOf(String str) {
        return (LiveCastLiveScreenMode) Enum.valueOf(LiveCastLiveScreenMode.class, str);
    }

    public LiveCastLiveScreenMode(String str, int i) {
    }
}
