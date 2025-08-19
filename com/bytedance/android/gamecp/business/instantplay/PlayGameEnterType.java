package com.bytedance.android.gamecp.business.instantplay;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PlayGameEnterType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlayGameEnterType[] $VALUES;
    public static final PlayGameEnterType CLOUD_GAME;
    public static final PlayGameEnterType MOBILE_GAME;
    public static final PlayGameEnterType PC_GAME;
    public static final PlayGameEnterType SIMULATOR;
    public static final PlayGameEnterType UNKNOWN;
    public final int value;

    public static EnumEntries<PlayGameEnterType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PlayGameEnterType[] values() {
        return (PlayGameEnterType[]) $VALUES.clone();
    }

    static {
        PlayGameEnterType playGameEnterType = new PlayGameEnterType("UNKNOWN", 0, 0);
        UNKNOWN = playGameEnterType;
        PlayGameEnterType playGameEnterType2 = new PlayGameEnterType("MOBILE_GAME", 1, 1);
        MOBILE_GAME = playGameEnterType2;
        PlayGameEnterType playGameEnterType3 = new PlayGameEnterType("CLOUD_GAME", 2, 2);
        CLOUD_GAME = playGameEnterType3;
        PlayGameEnterType playGameEnterType4 = new PlayGameEnterType("PC_GAME", 3, 3);
        PC_GAME = playGameEnterType4;
        PlayGameEnterType playGameEnterType5 = new PlayGameEnterType("SIMULATOR", 4, 4);
        SIMULATOR = playGameEnterType5;
        PlayGameEnterType[] playGameEnterTypeArr = {playGameEnterType, playGameEnterType2, playGameEnterType3, playGameEnterType4, playGameEnterType5};
        $VALUES = playGameEnterTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playGameEnterTypeArr);
    }

    public static PlayGameEnterType valueOf(String str) {
        return (PlayGameEnterType) Enum.valueOf(PlayGameEnterType.class, str);
    }

    public PlayGameEnterType(String str, int i, int i2) {
        this.value = i2;
    }
}
