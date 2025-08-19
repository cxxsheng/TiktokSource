package com.bytedance.android.ec.core.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes38.dex */
public final class PagingLoadingStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PagingLoadingStatus[] $VALUES;
    public static final PagingLoadingStatus SUCCESS = new PagingLoadingStatus("SUCCESS", 0);
    public static final PagingLoadingStatus ERROR = new PagingLoadingStatus("ERROR", 1);
    public static final PagingLoadingStatus LOADING = new PagingLoadingStatus("LOADING", 2);
    public static final PagingLoadingStatus END = new PagingLoadingStatus("END", 3);

    public static final /* synthetic */ PagingLoadingStatus[] $values() {
        return new PagingLoadingStatus[]{SUCCESS, ERROR, LOADING, END};
    }

    public static EnumEntries<PagingLoadingStatus> getEntries() {
        return $ENTRIES;
    }

    public static PagingLoadingStatus[] values() {
        return (PagingLoadingStatus[]) $VALUES.clone();
    }

    static {
        PagingLoadingStatus[] pagingLoadingStatusArr$values = $values();
        $VALUES = pagingLoadingStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(pagingLoadingStatusArr$values);
    }

    public static PagingLoadingStatus valueOf(String str) {
        return (PagingLoadingStatus) Enum.valueOf(PagingLoadingStatus.class, str);
    }

    public PagingLoadingStatus(String str, int i) {
    }
}
