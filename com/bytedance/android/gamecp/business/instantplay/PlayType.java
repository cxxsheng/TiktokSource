package com.bytedance.android.gamecp.business.instantplay;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class PlayType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlayType[] $VALUES;
    public static final PlayType INTERACTION_PLAY;
    public static final PlayType TEAM_PLAY;

    public static EnumEntries<PlayType> getEntries() {
        return $ENTRIES;
    }

    public static PlayType[] values() {
        return (PlayType[]) $VALUES.clone();
    }

    static {
        PlayType playType = new PlayType("TEAM_PLAY", 0);
        TEAM_PLAY = playType;
        PlayType playType2 = new PlayType("INTERACTION_PLAY", 1);
        INTERACTION_PLAY = playType2;
        PlayType[] playTypeArr = {playType, playType2};
        $VALUES = playTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playTypeArr);
    }

    public static PlayType valueOf(String str) {
        return (PlayType) Enum.valueOf(PlayType.class, str);
    }

    public PlayType(String str, int i) {
    }
}
