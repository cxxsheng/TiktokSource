package com.bytedance.android.live.liveinteract.plantform.dynamicframe.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class PlayType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlayType[] $VALUES;
    public static final PlayType PLAY_TYPE_NONE;
    public static final PlayType PLAY_TYPE_SEAT;
    public static final PlayType UNKNOWN;

    public static EnumEntries<PlayType> getEntries() {
        return $ENTRIES;
    }

    public static PlayType[] values() {
        return (PlayType[]) $VALUES.clone();
    }

    static {
        PlayType playType = new PlayType("UNKNOWN", 0);
        UNKNOWN = playType;
        PlayType playType2 = new PlayType("PLAY_TYPE_NONE", 1);
        PLAY_TYPE_NONE = playType2;
        PlayType playType3 = new PlayType("PLAY_TYPE_SEAT", 2);
        PLAY_TYPE_SEAT = playType3;
        PlayType[] playTypeArr = {playType, playType2, playType3};
        $VALUES = playTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playTypeArr);
    }

    public static PlayType valueOf(String str) {
        return (PlayType) Enum.valueOf(PlayType.class, str);
    }

    public PlayType(String str, int i) {
    }
}
