package com.bytedance.android.ec.model.live;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class LiveScreenMoveMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveScreenMoveMode[] $VALUES;
    public static final LiveScreenMoveMode LIVE_SCREEN_MOVE_NONE;
    public static final LiveScreenMoveMode LIVE_SCREEN_MOVE_UP;

    public static EnumEntries<LiveScreenMoveMode> getEntries() {
        return $ENTRIES;
    }

    public static LiveScreenMoveMode[] values() {
        return (LiveScreenMoveMode[]) $VALUES.clone();
    }

    static {
        LiveScreenMoveMode liveScreenMoveMode = new LiveScreenMoveMode("LIVE_SCREEN_MOVE_NONE", 0);
        LIVE_SCREEN_MOVE_NONE = liveScreenMoveMode;
        LiveScreenMoveMode liveScreenMoveMode2 = new LiveScreenMoveMode("LIVE_SCREEN_MOVE_UP", 1);
        LIVE_SCREEN_MOVE_UP = liveScreenMoveMode2;
        LiveScreenMoveMode[] liveScreenMoveModeArr = {liveScreenMoveMode, liveScreenMoveMode2};
        $VALUES = liveScreenMoveModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveScreenMoveModeArr);
    }

    public static LiveScreenMoveMode valueOf(String str) {
        return (LiveScreenMoveMode) Enum.valueOf(LiveScreenMoveMode.class, str);
    }

    public LiveScreenMoveMode(String str, int i) {
    }
}
