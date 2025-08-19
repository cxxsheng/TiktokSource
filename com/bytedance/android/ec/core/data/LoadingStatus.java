package com.bytedance.android.ec.core.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class LoadingStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LoadingStatus[] $VALUES;
    public static final LoadingStatus SUCCESS = new LoadingStatus("SUCCESS", 0);
    public static final LoadingStatus ERROR = new LoadingStatus("ERROR", 1);
    public static final LoadingStatus LOADING = new LoadingStatus("LOADING", 2);

    public static final /* synthetic */ LoadingStatus[] $values() {
        return new LoadingStatus[]{SUCCESS, ERROR, LOADING};
    }

    public static EnumEntries<LoadingStatus> getEntries() {
        return $ENTRIES;
    }

    public static LoadingStatus[] values() {
        return (LoadingStatus[]) $VALUES.clone();
    }

    static {
        LoadingStatus[] loadingStatusArr$values = $values();
        $VALUES = loadingStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(loadingStatusArr$values);
    }

    public static LoadingStatus valueOf(String str) {
        return (LoadingStatus) Enum.valueOf(LoadingStatus.class, str);
    }

    public LoadingStatus(String str, int i) {
    }
}
