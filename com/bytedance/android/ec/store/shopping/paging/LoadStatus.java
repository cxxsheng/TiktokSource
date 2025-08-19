package com.bytedance.android.ec.store.shopping.paging;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class LoadStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LoadStatus[] $VALUES;
    public static final LoadStatus Initialize;
    public static final LoadStatus InitializeEmpty;
    public static final LoadStatus InitializeError;
    public static final LoadStatus InitializeSuccess;
    public static final LoadStatus LoadMoreEnd;
    public static final LoadStatus LoadMoreError;
    public static final LoadStatus LoadMoreIn;
    public static final LoadStatus LoadMoreSuccess;
    public static final LoadStatus Refresh;
    public static final LoadStatus RefreshError;
    public static final LoadStatus RefreshWhenError;

    public static EnumEntries<LoadStatus> getEntries() {
        return $ENTRIES;
    }

    public static LoadStatus[] values() {
        return (LoadStatus[]) $VALUES.clone();
    }

    static {
        LoadStatus loadStatus = new LoadStatus("Initialize", 0);
        Initialize = loadStatus;
        LoadStatus loadStatus2 = new LoadStatus("InitializeSuccess", 1);
        InitializeSuccess = loadStatus2;
        LoadStatus loadStatus3 = new LoadStatus("InitializeError", 2);
        InitializeError = loadStatus3;
        LoadStatus loadStatus4 = new LoadStatus("InitializeEmpty", 3);
        InitializeEmpty = loadStatus4;
        LoadStatus loadStatus5 = new LoadStatus("LoadMoreIn", 4);
        LoadMoreIn = loadStatus5;
        LoadStatus loadStatus6 = new LoadStatus("LoadMoreSuccess", 5);
        LoadMoreSuccess = loadStatus6;
        LoadStatus loadStatus7 = new LoadStatus("LoadMoreError", 6);
        LoadMoreError = loadStatus7;
        LoadStatus loadStatus8 = new LoadStatus("LoadMoreEnd", 7);
        LoadMoreEnd = loadStatus8;
        LoadStatus loadStatus9 = new LoadStatus("Refresh", 8);
        Refresh = loadStatus9;
        LoadStatus loadStatus10 = new LoadStatus("RefreshError", 9);
        RefreshError = loadStatus10;
        LoadStatus loadStatus11 = new LoadStatus("RefreshWhenError", 10);
        RefreshWhenError = loadStatus11;
        LoadStatus[] loadStatusArr = {loadStatus, loadStatus2, loadStatus3, loadStatus4, loadStatus5, loadStatus6, loadStatus7, loadStatus8, loadStatus9, loadStatus10, loadStatus11};
        $VALUES = loadStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(loadStatusArr);
    }

    public static LoadStatus valueOf(String str) {
        return (LoadStatus) Enum.valueOf(LoadStatus.class, str);
    }

    public LoadStatus(String str, int i) {
    }
}
