package com.bytedance.android.gamecp.base.orderdownload;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class GameDownloadSdkInitStatusEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GameDownloadSdkInitStatusEnum[] $VALUES;
    public static final GameDownloadSdkInitStatusEnum DEFAULT;
    public static final GameDownloadSdkInitStatusEnum INIT_FINISH;
    public static final GameDownloadSdkInitStatusEnum WAIT_INIT;
    public final int v;

    public static EnumEntries<GameDownloadSdkInitStatusEnum> getEntries() {
        return $ENTRIES;
    }

    public final int getV() {
        return this.v;
    }

    public static GameDownloadSdkInitStatusEnum[] values() {
        return (GameDownloadSdkInitStatusEnum[]) $VALUES.clone();
    }

    static {
        GameDownloadSdkInitStatusEnum gameDownloadSdkInitStatusEnum = new GameDownloadSdkInitStatusEnum("DEFAULT", 0, -1);
        DEFAULT = gameDownloadSdkInitStatusEnum;
        GameDownloadSdkInitStatusEnum gameDownloadSdkInitStatusEnum2 = new GameDownloadSdkInitStatusEnum("INIT_FINISH", 1, 0);
        INIT_FINISH = gameDownloadSdkInitStatusEnum2;
        GameDownloadSdkInitStatusEnum gameDownloadSdkInitStatusEnum3 = new GameDownloadSdkInitStatusEnum("WAIT_INIT", 2, 1);
        WAIT_INIT = gameDownloadSdkInitStatusEnum3;
        GameDownloadSdkInitStatusEnum[] gameDownloadSdkInitStatusEnumArr = {gameDownloadSdkInitStatusEnum, gameDownloadSdkInitStatusEnum2, gameDownloadSdkInitStatusEnum3};
        $VALUES = gameDownloadSdkInitStatusEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(gameDownloadSdkInitStatusEnumArr);
    }

    public static GameDownloadSdkInitStatusEnum valueOf(String str) {
        return (GameDownloadSdkInitStatusEnum) Enum.valueOf(GameDownloadSdkInitStatusEnum.class, str);
    }

    public GameDownloadSdkInitStatusEnum(String str, int i, int i2) {
        this.v = i2;
    }
}
