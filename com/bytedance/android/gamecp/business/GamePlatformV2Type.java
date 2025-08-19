package com.bytedance.android.gamecp.business;

import X.C19615011hx;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class GamePlatformV2Type {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GamePlatformV2Type[] $VALUES;
    public static final GamePlatformV2Type CLOUD_PLAY;
    public static final C19615011hx Companion;
    public static final GamePlatformV2Type MINI_GAME;
    public static final GamePlatformV2Type MOBILE_GAME;
    public static final GamePlatformV2Type PAGE_GAME;
    public static final GamePlatformV2Type PC_GAME;
    public static final GamePlatformV2Type UNKNOWN;
    public final int type;

    public static EnumEntries<GamePlatformV2Type> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static GamePlatformV2Type[] values() {
        return (GamePlatformV2Type[]) $VALUES.clone();
    }

    static {
        GamePlatformV2Type gamePlatformV2Type = new GamePlatformV2Type("UNKNOWN", 0, 0);
        UNKNOWN = gamePlatformV2Type;
        GamePlatformV2Type gamePlatformV2Type2 = new GamePlatformV2Type("MOBILE_GAME", 1, 1);
        MOBILE_GAME = gamePlatformV2Type2;
        GamePlatformV2Type gamePlatformV2Type3 = new GamePlatformV2Type("PC_GAME", 2, 2);
        PC_GAME = gamePlatformV2Type3;
        GamePlatformV2Type gamePlatformV2Type4 = new GamePlatformV2Type("MINI_GAME", 3, 3);
        MINI_GAME = gamePlatformV2Type4;
        GamePlatformV2Type gamePlatformV2Type5 = new GamePlatformV2Type("PAGE_GAME", 4, 4);
        PAGE_GAME = gamePlatformV2Type5;
        GamePlatformV2Type gamePlatformV2Type6 = new GamePlatformV2Type("CLOUD_PLAY", 5, 5);
        CLOUD_PLAY = gamePlatformV2Type6;
        GamePlatformV2Type[] gamePlatformV2TypeArr = {gamePlatformV2Type, gamePlatformV2Type2, gamePlatformV2Type3, gamePlatformV2Type4, gamePlatformV2Type5, gamePlatformV2Type6};
        $VALUES = gamePlatformV2TypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(gamePlatformV2TypeArr);
        Companion = new C19615011hx();
    }

    public static GamePlatformV2Type valueOf(String str) {
        return (GamePlatformV2Type) Enum.valueOf(GamePlatformV2Type.class, str);
    }

    public GamePlatformV2Type(String str, int i, int i2) {
        this.type = i2;
    }
}
