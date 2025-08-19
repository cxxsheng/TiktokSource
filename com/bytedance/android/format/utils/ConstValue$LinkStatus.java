package com.bytedance.android.format.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes46.dex */
public final class ConstValue$LinkStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ConstValue$LinkStatus[] $VALUES;
    public static final ConstValue$LinkStatus LINK_STATUS_EMPTY;
    public static final ConstValue$LinkStatus LINK_STATUS_ERROR;
    public static final ConstValue$LinkStatus LINK_STATUS_INITIALIZING;
    public static final ConstValue$LinkStatus LINK_STATUS_NORMAL;

    public static EnumEntries<ConstValue$LinkStatus> getEntries() {
        return $ENTRIES;
    }

    public static ConstValue$LinkStatus[] values() {
        return (ConstValue$LinkStatus[]) $VALUES.clone();
    }

    static {
        ConstValue$LinkStatus constValue$LinkStatus = new ConstValue$LinkStatus("LINK_STATUS_EMPTY", 0);
        LINK_STATUS_EMPTY = constValue$LinkStatus;
        ConstValue$LinkStatus constValue$LinkStatus2 = new ConstValue$LinkStatus("LINK_STATUS_INITIALIZING", 1);
        LINK_STATUS_INITIALIZING = constValue$LinkStatus2;
        ConstValue$LinkStatus constValue$LinkStatus3 = new ConstValue$LinkStatus("LINK_STATUS_NORMAL", 2);
        LINK_STATUS_NORMAL = constValue$LinkStatus3;
        ConstValue$LinkStatus constValue$LinkStatus4 = new ConstValue$LinkStatus("LINK_STATUS_ERROR", 3);
        LINK_STATUS_ERROR = constValue$LinkStatus4;
        ConstValue$LinkStatus[] constValue$LinkStatusArr = {constValue$LinkStatus, constValue$LinkStatus2, constValue$LinkStatus3, constValue$LinkStatus4};
        $VALUES = constValue$LinkStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(constValue$LinkStatusArr);
    }

    public static ConstValue$LinkStatus valueOf(String str) {
        return (ConstValue$LinkStatus) Enum.valueOf(ConstValue$LinkStatus.class, str);
    }

    public ConstValue$LinkStatus(String str, int i) {
    }
}
