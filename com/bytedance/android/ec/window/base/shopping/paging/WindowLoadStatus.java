package com.bytedance.android.ec.window.base.shopping.paging;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class WindowLoadStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WindowLoadStatus[] $VALUES;
    public static final WindowLoadStatus Initialize;
    public static final WindowLoadStatus InitializeEmpty;
    public static final WindowLoadStatus InitializeError;
    public static final WindowLoadStatus InitializeSuccess;
    public static final WindowLoadStatus LoadMoreEnd;
    public static final WindowLoadStatus LoadMoreError;
    public static final WindowLoadStatus LoadMoreIn;
    public static final WindowLoadStatus LoadMoreSuccess;
    public static final WindowLoadStatus Refresh;
    public static final WindowLoadStatus RefreshError;
    public static final WindowLoadStatus RefreshWhenError;

    public static EnumEntries<WindowLoadStatus> getEntries() {
        return $ENTRIES;
    }

    public static WindowLoadStatus[] values() {
        return (WindowLoadStatus[]) $VALUES.clone();
    }

    static {
        WindowLoadStatus windowLoadStatus = new WindowLoadStatus("Initialize", 0);
        Initialize = windowLoadStatus;
        WindowLoadStatus windowLoadStatus2 = new WindowLoadStatus("InitializeSuccess", 1);
        InitializeSuccess = windowLoadStatus2;
        WindowLoadStatus windowLoadStatus3 = new WindowLoadStatus("InitializeError", 2);
        InitializeError = windowLoadStatus3;
        WindowLoadStatus windowLoadStatus4 = new WindowLoadStatus("InitializeEmpty", 3);
        InitializeEmpty = windowLoadStatus4;
        WindowLoadStatus windowLoadStatus5 = new WindowLoadStatus("LoadMoreIn", 4);
        LoadMoreIn = windowLoadStatus5;
        WindowLoadStatus windowLoadStatus6 = new WindowLoadStatus("LoadMoreSuccess", 5);
        LoadMoreSuccess = windowLoadStatus6;
        WindowLoadStatus windowLoadStatus7 = new WindowLoadStatus("LoadMoreError", 6);
        LoadMoreError = windowLoadStatus7;
        WindowLoadStatus windowLoadStatus8 = new WindowLoadStatus("LoadMoreEnd", 7);
        LoadMoreEnd = windowLoadStatus8;
        WindowLoadStatus windowLoadStatus9 = new WindowLoadStatus("Refresh", 8);
        Refresh = windowLoadStatus9;
        WindowLoadStatus windowLoadStatus10 = new WindowLoadStatus("RefreshError", 9);
        RefreshError = windowLoadStatus10;
        WindowLoadStatus windowLoadStatus11 = new WindowLoadStatus("RefreshWhenError", 10);
        RefreshWhenError = windowLoadStatus11;
        WindowLoadStatus[] windowLoadStatusArr = {windowLoadStatus, windowLoadStatus2, windowLoadStatus3, windowLoadStatus4, windowLoadStatus5, windowLoadStatus6, windowLoadStatus7, windowLoadStatus8, windowLoadStatus9, windowLoadStatus10, windowLoadStatus11};
        $VALUES = windowLoadStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(windowLoadStatusArr);
    }

    public static WindowLoadStatus valueOf(String str) {
        return (WindowLoadStatus) Enum.valueOf(WindowLoadStatus.class, str);
    }

    public WindowLoadStatus(String str, int i) {
    }
}
