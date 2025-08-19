package com.bytedance.android.gamecp.base.core.service.depend;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class GameOrientation {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GameOrientation[] $VALUES;
    public static final Companion Companion;
    public static final GameOrientation LANDSCAPE;
    public static final GameOrientation PORTRAIT;
    public static final GameOrientation UNKNOWN;
    public final int type;

    public static EnumEntries<GameOrientation> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static GameOrientation[] values() {
        return (GameOrientation[]) $VALUES.clone();
    }

    static {
        GameOrientation gameOrientation = new GameOrientation("UNKNOWN", 0, -1);
        UNKNOWN = gameOrientation;
        GameOrientation gameOrientation2 = new GameOrientation("LANDSCAPE", 1, 0);
        LANDSCAPE = gameOrientation2;
        GameOrientation gameOrientation3 = new GameOrientation("PORTRAIT", 2, 1);
        PORTRAIT = gameOrientation3;
        GameOrientation[] gameOrientationArr = {gameOrientation, gameOrientation2, gameOrientation3};
        $VALUES = gameOrientationArr;
        $ENTRIES = EnumEntriesKt.enumEntries(gameOrientationArr);
        Companion = new Companion();
    }

    public static GameOrientation valueOf(String str) {
        return (GameOrientation) Enum.valueOf(GameOrientation.class, str);
    }

    public static final class Companion {
        public final GameOrientation from(Integer num) {
            for (GameOrientation gameOrientation : GameOrientation.values()) {
                int type = gameOrientation.getType();
                if (num != null && type == num.intValue()) {
                    return gameOrientation;
                }
            }
            return GameOrientation.UNKNOWN;
        }
    }

    public GameOrientation(String str, int i, int i2) {
        this.type = i2;
    }
}
