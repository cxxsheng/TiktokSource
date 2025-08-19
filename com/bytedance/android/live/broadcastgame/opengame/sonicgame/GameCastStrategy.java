package com.bytedance.android.live.broadcastgame.opengame.sonicgame;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class GameCastStrategy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GameCastStrategy[] $VALUES;
    public static final GameCastStrategy NONE;
    public static final GameCastStrategy VIDEO_CHATROOM;
    public static final GameCastStrategy VIDEO_SINGLE;

    public static EnumEntries<GameCastStrategy> getEntries() {
        return $ENTRIES;
    }

    public static GameCastStrategy[] values() {
        return (GameCastStrategy[]) $VALUES.clone();
    }

    static {
        GameCastStrategy gameCastStrategy = new GameCastStrategy("NONE", 0);
        NONE = gameCastStrategy;
        GameCastStrategy gameCastStrategy2 = new GameCastStrategy("VIDEO_SINGLE", 1);
        VIDEO_SINGLE = gameCastStrategy2;
        GameCastStrategy gameCastStrategy3 = new GameCastStrategy("VIDEO_CHATROOM", 2);
        VIDEO_CHATROOM = gameCastStrategy3;
        GameCastStrategy[] gameCastStrategyArr = {gameCastStrategy, gameCastStrategy2, gameCastStrategy3};
        $VALUES = gameCastStrategyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(gameCastStrategyArr);
    }

    public static GameCastStrategy valueOf(String str) {
        return (GameCastStrategy) Enum.valueOf(GameCastStrategy.class, str);
    }

    public GameCastStrategy(String str, int i) {
    }
}
