package com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class GameOrientation {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GameOrientation[] $VALUES;
    public static final GameOrientation LANDSCAPE;
    public static final GameOrientation PORTRAIT;
    public static final GameOrientation UNKNOWN;
    public final int value;

    public static EnumEntries<GameOrientation> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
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
    }

    public static GameOrientation valueOf(String str) {
        return (GameOrientation) Enum.valueOf(GameOrientation.class, str);
    }

    public GameOrientation(String str, int i, int i2) {
        this.value = i2;
    }
}
