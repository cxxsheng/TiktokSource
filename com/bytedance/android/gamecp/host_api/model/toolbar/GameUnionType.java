package com.bytedance.android.gamecp.host_api.model.toolbar;

import X.C2561509u6;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes51.dex */
public final class GameUnionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GameUnionType[] $VALUES;
    public static final C2561509u6 Companion;
    public static final GameUnionType NON_UNION_GAME;
    public static final GameUnionType UNION_GAME;
    public final long type;

    public static EnumEntries<GameUnionType> getEntries() {
        return $ENTRIES;
    }

    public final long getType() {
        return this.type;
    }

    public static GameUnionType[] values() {
        return (GameUnionType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.09u6] */
    static {
        GameUnionType gameUnionType = new GameUnionType("UNION_GAME", 0, 0L);
        UNION_GAME = gameUnionType;
        GameUnionType gameUnionType2 = new GameUnionType("NON_UNION_GAME", 1, 1L);
        NON_UNION_GAME = gameUnionType2;
        GameUnionType[] gameUnionTypeArr = {gameUnionType, gameUnionType2};
        $VALUES = gameUnionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(gameUnionTypeArr);
        Companion = new Object() { // from class: X.09u6
        };
    }

    public static GameUnionType valueOf(String str) {
        return (GameUnionType) Enum.valueOf(GameUnionType.class, str);
    }

    public GameUnionType(String str, int i, long j) {
        this.type = j;
    }
}
