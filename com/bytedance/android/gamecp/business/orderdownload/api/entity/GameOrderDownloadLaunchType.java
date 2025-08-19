package com.bytedance.android.gamecp.business.orderdownload.api.entity;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class GameOrderDownloadLaunchType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GameOrderDownloadLaunchType[] $VALUES;
    public static final GameOrderDownloadLaunchType COLD;
    public static final GameOrderDownloadLaunchType TIMER;
    public static final GameOrderDownloadLaunchType WARM;
    public static final GameOrderDownloadLaunchType WEB_SOCKET;

    public static EnumEntries<GameOrderDownloadLaunchType> getEntries() {
        return $ENTRIES;
    }

    public static GameOrderDownloadLaunchType[] values() {
        return (GameOrderDownloadLaunchType[]) $VALUES.clone();
    }

    static {
        GameOrderDownloadLaunchType gameOrderDownloadLaunchType = new GameOrderDownloadLaunchType("COLD", 0);
        COLD = gameOrderDownloadLaunchType;
        GameOrderDownloadLaunchType gameOrderDownloadLaunchType2 = new GameOrderDownloadLaunchType("WARM", 1);
        WARM = gameOrderDownloadLaunchType2;
        GameOrderDownloadLaunchType gameOrderDownloadLaunchType3 = new GameOrderDownloadLaunchType("TIMER", 2);
        TIMER = gameOrderDownloadLaunchType3;
        GameOrderDownloadLaunchType gameOrderDownloadLaunchType4 = new GameOrderDownloadLaunchType("WEB_SOCKET", 3);
        WEB_SOCKET = gameOrderDownloadLaunchType4;
        GameOrderDownloadLaunchType[] gameOrderDownloadLaunchTypeArr = {gameOrderDownloadLaunchType, gameOrderDownloadLaunchType2, gameOrderDownloadLaunchType3, gameOrderDownloadLaunchType4};
        $VALUES = gameOrderDownloadLaunchTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(gameOrderDownloadLaunchTypeArr);
    }

    public static GameOrderDownloadLaunchType valueOf(String str) {
        return (GameOrderDownloadLaunchType) Enum.valueOf(GameOrderDownloadLaunchType.class, str);
    }

    public GameOrderDownloadLaunchType(String str, int i) {
    }
}
