package com.bytedance.android.gamecp.business.orderdownload.order.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class GameOrderDownloadTriggerFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GameOrderDownloadTriggerFrom[] $VALUES;
    public static final GameOrderDownloadTriggerFrom USER_ACTIVE;
    public static final GameOrderDownloadTriggerFrom WEB_SOCKET;
    public final int value;

    public static EnumEntries<GameOrderDownloadTriggerFrom> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static GameOrderDownloadTriggerFrom[] values() {
        return (GameOrderDownloadTriggerFrom[]) $VALUES.clone();
    }

    static {
        GameOrderDownloadTriggerFrom gameOrderDownloadTriggerFrom = new GameOrderDownloadTriggerFrom("USER_ACTIVE", 0, 0);
        USER_ACTIVE = gameOrderDownloadTriggerFrom;
        GameOrderDownloadTriggerFrom gameOrderDownloadTriggerFrom2 = new GameOrderDownloadTriggerFrom("WEB_SOCKET", 1, 1);
        WEB_SOCKET = gameOrderDownloadTriggerFrom2;
        GameOrderDownloadTriggerFrom[] gameOrderDownloadTriggerFromArr = {gameOrderDownloadTriggerFrom, gameOrderDownloadTriggerFrom2};
        $VALUES = gameOrderDownloadTriggerFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(gameOrderDownloadTriggerFromArr);
    }

    public static GameOrderDownloadTriggerFrom valueOf(String str) {
        return (GameOrderDownloadTriggerFrom) Enum.valueOf(GameOrderDownloadTriggerFrom.class, str);
    }

    public GameOrderDownloadTriggerFrom(String str, int i, int i2) {
        this.value = i2;
    }
}
