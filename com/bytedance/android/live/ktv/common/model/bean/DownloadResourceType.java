package com.bytedance.android.live.ktv.common.model.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class DownloadResourceType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DownloadResourceType[] $VALUES;
    public static final DownloadResourceType MAIN_RESOURCE;
    public static final DownloadResourceType OTHER_RESOURCE;
    public final int value;

    public static EnumEntries<DownloadResourceType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static DownloadResourceType[] values() {
        return (DownloadResourceType[]) $VALUES.clone();
    }

    static {
        DownloadResourceType downloadResourceType = new DownloadResourceType("MAIN_RESOURCE", 0, 1);
        MAIN_RESOURCE = downloadResourceType;
        DownloadResourceType downloadResourceType2 = new DownloadResourceType("OTHER_RESOURCE", 1, 2);
        OTHER_RESOURCE = downloadResourceType2;
        DownloadResourceType[] downloadResourceTypeArr = {downloadResourceType, downloadResourceType2};
        $VALUES = downloadResourceTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(downloadResourceTypeArr);
    }

    public static DownloadResourceType valueOf(String str) {
        return (DownloadResourceType) Enum.valueOf(DownloadResourceType.class, str);
    }

    public DownloadResourceType(String str, int i, int i2) {
        this.value = i2;
    }
}
