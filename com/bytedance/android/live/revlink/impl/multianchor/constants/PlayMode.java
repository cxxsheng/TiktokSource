package com.bytedance.android.live.revlink.impl.multianchor.constants;

import X.C1828820xa9;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class PlayMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlayMode[] $VALUES;
    public static final PlayMode PERSONAL_PK;
    public static final PlayMode TEAM_PK;

    public static EnumEntries<PlayMode> getEntries() {
        return $ENTRIES;
    }

    public static PlayMode[] values() {
        return (PlayMode[]) $VALUES.clone();
    }

    public final int toJsbPkMode() {
        if (this == PERSONAL_PK) {
            return 1;
        }
        if (this == TEAM_PK) {
            return 2;
        }
        return 0;
    }

    public final int toNetFormat() {
        int i = C1828820xa9.LIZ[ordinal()];
        if (i == 1) {
            return 1;
        }
        if (i == 2) {
            return 2;
        }
        return 0;
    }

    @Override // java.lang.Enum
    public String toString() {
        if (this == PERSONAL_PK) {
            return "personal_pk";
        }
        if (this == TEAM_PK) {
            return "team_pk";
        }
        return "unknown";
    }

    static {
        PlayMode playMode = new PlayMode("PERSONAL_PK", 0);
        PERSONAL_PK = playMode;
        PlayMode playMode2 = new PlayMode("TEAM_PK", 1);
        TEAM_PK = playMode2;
        PlayMode[] playModeArr = {playMode, playMode2};
        $VALUES = playModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playModeArr);
    }

    public static PlayMode valueOf(String str) {
        return (PlayMode) Enum.valueOf(PlayMode.class, str);
    }

    public PlayMode(String str, int i) {
    }
}
