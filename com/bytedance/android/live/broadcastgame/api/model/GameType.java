package com.bytedance.android.live.broadcastgame.api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class GameType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GameType[] $VALUES;
    public static final GameType CloudGame;
    public static final GameType EffectGame;
    public static final GameType WGameX;
    public static final GameType WMiniGame;
    public final int value;

    public static EnumEntries<GameType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static GameType[] values() {
        return (GameType[]) $VALUES.clone();
    }

    static {
        GameType gameType = new GameType("EffectGame", 0, 1);
        EffectGame = gameType;
        GameType gameType2 = new GameType("WMiniGame", 1, 2);
        WMiniGame = gameType2;
        GameType gameType3 = new GameType("WGameX", 2, 3);
        WGameX = gameType3;
        GameType gameType4 = new GameType("CloudGame", 3, 4);
        CloudGame = gameType4;
        GameType[] gameTypeArr = {gameType, gameType2, gameType3, gameType4};
        $VALUES = gameTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(gameTypeArr);
    }

    public static GameType valueOf(String str) {
        return (GameType) Enum.valueOf(GameType.class, str);
    }

    public GameType(String str, int i, int i2) {
        this.value = i2;
    }
}
