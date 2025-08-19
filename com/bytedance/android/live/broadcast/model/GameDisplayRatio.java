package com.bytedance.android.live.broadcast.model;

import X.C1447380nev;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class GameDisplayRatio {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GameDisplayRatio[] $VALUES;
    public static final C1447380nev Companion;
    public static final GameDisplayRatio RATIO_16_9;
    public static final GameDisplayRatio RATIO_4_3;
    public static final GameDisplayRatio RATIO_ORIGINAL;
    public final int h;
    public final int w;

    public static EnumEntries<GameDisplayRatio> getEntries() {
        return $ENTRIES;
    }

    public final int getH() {
        return this.h;
    }

    public final int getW() {
        return this.w;
    }

    public static GameDisplayRatio[] values() {
        return (GameDisplayRatio[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0nev] */
    static {
        GameDisplayRatio gameDisplayRatio = new GameDisplayRatio("RATIO_ORIGINAL", 0, 0, 0);
        RATIO_ORIGINAL = gameDisplayRatio;
        GameDisplayRatio gameDisplayRatio2 = new GameDisplayRatio("RATIO_16_9", 1, 16, 9);
        RATIO_16_9 = gameDisplayRatio2;
        GameDisplayRatio gameDisplayRatio3 = new GameDisplayRatio("RATIO_4_3", 2, 4, 3);
        RATIO_4_3 = gameDisplayRatio3;
        GameDisplayRatio[] gameDisplayRatioArr = {gameDisplayRatio, gameDisplayRatio2, gameDisplayRatio3};
        $VALUES = gameDisplayRatioArr;
        $ENTRIES = EnumEntriesKt.enumEntries(gameDisplayRatioArr);
        Companion = new Object() { // from class: X.0nev
        };
    }

    public static GameDisplayRatio valueOf(String str) {
        return (GameDisplayRatio) Enum.valueOf(GameDisplayRatio.class, str);
    }

    public GameDisplayRatio(String str, int i, int i2, int i3) {
        this.w = i2;
        this.h = i3;
    }
}
