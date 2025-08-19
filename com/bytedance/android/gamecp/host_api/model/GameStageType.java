package com.bytedance.android.gamecp.host_api.model;

import X.C0AXL;
import X.C0AXM;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes51.dex */
public final class GameStageType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GameStageType[] $VALUES;
    public static final C0AXM Companion;
    public static final GameStageType DOWNLOAD;
    public static final GameStageType NONE;
    public static final GameStageType RESERVATION;
    public static final GameStageType TEST;
    public final int type;

    public static EnumEntries<GameStageType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static GameStageType[] values() {
        return (GameStageType[]) $VALUES.clone();
    }

    public final String toTrackString() {
        if (C0AXL.LIZ[ordinal()] != 1) {
            return "download_page";
        }
        return "book_page";
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0AXM] */
    static {
        GameStageType gameStageType = new GameStageType("NONE", 0, 0);
        NONE = gameStageType;
        GameStageType gameStageType2 = new GameStageType("RESERVATION", 1, 10);
        RESERVATION = gameStageType2;
        GameStageType gameStageType3 = new GameStageType("TEST", 2, 20);
        TEST = gameStageType3;
        GameStageType gameStageType4 = new GameStageType("DOWNLOAD", 3, 30);
        DOWNLOAD = gameStageType4;
        GameStageType[] gameStageTypeArr = {gameStageType, gameStageType2, gameStageType3, gameStageType4};
        $VALUES = gameStageTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(gameStageTypeArr);
        Companion = new Object() { // from class: X.0AXM
        };
    }

    public static GameStageType valueOf(String str) {
        return (GameStageType) Enum.valueOf(GameStageType.class, str);
    }

    public GameStageType(String str, int i, int i2) {
        this.type = i2;
    }
}
