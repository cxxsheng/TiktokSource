package com.bytedance.android.gamecp.business.orderdownload.gameresource.preres;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class GResDownloadFlag {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GResDownloadFlag[] $VALUES;
    public static final GResDownloadFlag DOWNLOAD_OFFLINE;
    public static final GResDownloadFlag NOT_START;
    public static final GResDownloadFlag START_DOWNLOAD;
    public final int flag;

    public static EnumEntries<GResDownloadFlag> getEntries() {
        return $ENTRIES;
    }

    public final int getFlag() {
        return this.flag;
    }

    public static GResDownloadFlag[] values() {
        return (GResDownloadFlag[]) $VALUES.clone();
    }

    static {
        GResDownloadFlag gResDownloadFlag = new GResDownloadFlag("NOT_START", 0, 0);
        NOT_START = gResDownloadFlag;
        GResDownloadFlag gResDownloadFlag2 = new GResDownloadFlag("START_DOWNLOAD", 1, 1);
        START_DOWNLOAD = gResDownloadFlag2;
        GResDownloadFlag gResDownloadFlag3 = new GResDownloadFlag("DOWNLOAD_OFFLINE", 2, 2);
        DOWNLOAD_OFFLINE = gResDownloadFlag3;
        GResDownloadFlag[] gResDownloadFlagArr = {gResDownloadFlag, gResDownloadFlag2, gResDownloadFlag3};
        $VALUES = gResDownloadFlagArr;
        $ENTRIES = EnumEntriesKt.enumEntries(gResDownloadFlagArr);
    }

    public static GResDownloadFlag valueOf(String str) {
        return (GResDownloadFlag) Enum.valueOf(GResDownloadFlag.class, str);
    }

    public GResDownloadFlag(String str, int i, int i2) {
        this.flag = i2;
    }
}
