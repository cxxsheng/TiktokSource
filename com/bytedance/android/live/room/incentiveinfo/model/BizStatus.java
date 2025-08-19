package com.bytedance.android.live.room.incentiveinfo.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class BizStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BizStatus[] $VALUES;
    public static final BizStatus END;
    public static final BizStatus NEW_ORDER;
    public static final BizStatus START;
    public static final BizStatus UNKNOW;
    public static final BizStatus UPDATE;
    public final long value;

    public static EnumEntries<BizStatus> getEntries() {
        return $ENTRIES;
    }

    public final long getValue() {
        return this.value;
    }

    public static BizStatus[] values() {
        return (BizStatus[]) $VALUES.clone();
    }

    static {
        BizStatus bizStatus = new BizStatus("UNKNOW", 0, 0L);
        UNKNOW = bizStatus;
        BizStatus bizStatus2 = new BizStatus("START", 1, 1L);
        START = bizStatus2;
        BizStatus bizStatus3 = new BizStatus("END", 2, 2L);
        END = bizStatus3;
        BizStatus bizStatus4 = new BizStatus("UPDATE", 3, 3L);
        UPDATE = bizStatus4;
        BizStatus bizStatus5 = new BizStatus("NEW_ORDER", 4, 4L);
        NEW_ORDER = bizStatus5;
        BizStatus[] bizStatusArr = {bizStatus, bizStatus2, bizStatus3, bizStatus4, bizStatus5};
        $VALUES = bizStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(bizStatusArr);
    }

    public static BizStatus valueOf(String str) {
        return (BizStatus) Enum.valueOf(BizStatus.class, str);
    }

    public BizStatus(String str, int i, long j) {
        this.value = j;
    }
}
