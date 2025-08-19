package com.bytedance.android.format.live.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes46.dex */
public final class FormatLiveErrorStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FormatLiveErrorStatus[] $VALUES;
    public static final FormatLiveErrorStatus ERROR;
    public static final FormatLiveErrorStatus LOADING;
    public static final FormatLiveErrorStatus NORMAL;

    public static EnumEntries<FormatLiveErrorStatus> getEntries() {
        return $ENTRIES;
    }

    public static FormatLiveErrorStatus[] values() {
        return (FormatLiveErrorStatus[]) $VALUES.clone();
    }

    static {
        FormatLiveErrorStatus formatLiveErrorStatus = new FormatLiveErrorStatus("NORMAL", 0);
        NORMAL = formatLiveErrorStatus;
        FormatLiveErrorStatus formatLiveErrorStatus2 = new FormatLiveErrorStatus("LOADING", 1);
        LOADING = formatLiveErrorStatus2;
        FormatLiveErrorStatus formatLiveErrorStatus3 = new FormatLiveErrorStatus("ERROR", 2);
        ERROR = formatLiveErrorStatus3;
        FormatLiveErrorStatus[] formatLiveErrorStatusArr = {formatLiveErrorStatus, formatLiveErrorStatus2, formatLiveErrorStatus3};
        $VALUES = formatLiveErrorStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(formatLiveErrorStatusArr);
    }

    public static FormatLiveErrorStatus valueOf(String str) {
        return (FormatLiveErrorStatus) Enum.valueOf(FormatLiveErrorStatus.class, str);
    }

    public FormatLiveErrorStatus(String str, int i) {
    }
}
