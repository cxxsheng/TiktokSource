package com.bytedance.android.gamecp.business;

import X.C19614311hq;
import X.C19614611ht;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class GamePlatformType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GamePlatformType[] $VALUES;
    public static final GamePlatformType CLOUD_PLAY;
    public static final C19614611ht Companion;
    public static final GamePlatformType MINI_GAME;
    public static final GamePlatformType MINI_PLAY;
    public static final GamePlatformType MOBILE_GAME;
    public static final GamePlatformType PC_GAME;
    public static final GamePlatformType UNKNOWN;
    public final int type;

    public static EnumEntries<GamePlatformType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static GamePlatformType[] values() {
        return (GamePlatformType[]) $VALUES.clone();
    }

    public final String toTrackString() {
        int i = C19614311hq.LIZ[ordinal()];
        if (i == 1) {
            return "app";
        }
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    return "app";
                }
                return "pc";
            }
            return "mini_play";
        }
        return "mini";
    }

    static {
        GamePlatformType gamePlatformType = new GamePlatformType("UNKNOWN", 0, 0);
        UNKNOWN = gamePlatformType;
        GamePlatformType gamePlatformType2 = new GamePlatformType("MOBILE_GAME", 1, 1);
        MOBILE_GAME = gamePlatformType2;
        GamePlatformType gamePlatformType3 = new GamePlatformType("MINI_GAME", 2, 2);
        MINI_GAME = gamePlatformType3;
        GamePlatformType gamePlatformType4 = new GamePlatformType("MINI_PLAY", 3, 3);
        MINI_PLAY = gamePlatformType4;
        GamePlatformType gamePlatformType5 = new GamePlatformType("CLOUD_PLAY", 4, 4);
        CLOUD_PLAY = gamePlatformType5;
        GamePlatformType gamePlatformType6 = new GamePlatformType("PC_GAME", 5, 5);
        PC_GAME = gamePlatformType6;
        GamePlatformType[] gamePlatformTypeArr = {gamePlatformType, gamePlatformType2, gamePlatformType3, gamePlatformType4, gamePlatformType5, gamePlatformType6};
        $VALUES = gamePlatformTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(gamePlatformTypeArr);
        Companion = new C19614611ht();
    }

    public static GamePlatformType valueOf(String str) {
        return (GamePlatformType) Enum.valueOf(GamePlatformType.class, str);
    }

    public GamePlatformType(String str, int i, int i2) {
        this.type = i2;
    }
}
