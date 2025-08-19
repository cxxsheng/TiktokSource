package com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class GameStrategyUIStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GameStrategyUIStyle[] $VALUES;
    public static final GameStrategyUIStyle EMPTY;
    public static final GameStrategyUIStyle ERROR;
    public static final GameStrategyUIStyle ERROR_LOAD_MORE;
    public static final GameStrategyUIStyle LOADING;
    public static final GameStrategyUIStyle NORMAL;

    public static EnumEntries<GameStrategyUIStyle> getEntries() {
        return $ENTRIES;
    }

    public static GameStrategyUIStyle[] values() {
        return (GameStrategyUIStyle[]) $VALUES.clone();
    }

    static {
        GameStrategyUIStyle gameStrategyUIStyle = new GameStrategyUIStyle("NORMAL", 0);
        NORMAL = gameStrategyUIStyle;
        GameStrategyUIStyle gameStrategyUIStyle2 = new GameStrategyUIStyle("LOADING", 1);
        LOADING = gameStrategyUIStyle2;
        GameStrategyUIStyle gameStrategyUIStyle3 = new GameStrategyUIStyle("EMPTY", 2);
        EMPTY = gameStrategyUIStyle3;
        GameStrategyUIStyle gameStrategyUIStyle4 = new GameStrategyUIStyle("ERROR", 3);
        ERROR = gameStrategyUIStyle4;
        GameStrategyUIStyle gameStrategyUIStyle5 = new GameStrategyUIStyle("ERROR_LOAD_MORE", 4);
        ERROR_LOAD_MORE = gameStrategyUIStyle5;
        GameStrategyUIStyle[] gameStrategyUIStyleArr = {gameStrategyUIStyle, gameStrategyUIStyle2, gameStrategyUIStyle3, gameStrategyUIStyle4, gameStrategyUIStyle5};
        $VALUES = gameStrategyUIStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(gameStrategyUIStyleArr);
    }

    public static GameStrategyUIStyle valueOf(String str) {
        return (GameStrategyUIStyle) Enum.valueOf(GameStrategyUIStyle.class, str);
    }

    public GameStrategyUIStyle(String str, int i) {
    }
}
