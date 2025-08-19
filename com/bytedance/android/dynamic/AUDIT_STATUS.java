package com.bytedance.android.dynamic;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AUDIT_STATUS {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AUDIT_STATUS[] $VALUES;
    public static final AUDIT_STATUS FAILURE;
    public static final AUDIT_STATUS INPROGRESS;
    public static final AUDIT_STATUS SUCCESS;
    public final long value;

    public static EnumEntries<AUDIT_STATUS> getEntries() {
        return $ENTRIES;
    }

    public final long getValue() {
        return this.value;
    }

    public static AUDIT_STATUS[] values() {
        return (AUDIT_STATUS[]) $VALUES.clone();
    }

    static {
        AUDIT_STATUS audit_status = new AUDIT_STATUS("INPROGRESS", 0, 1L);
        INPROGRESS = audit_status;
        AUDIT_STATUS audit_status2 = new AUDIT_STATUS("FAILURE", 1, 2L);
        FAILURE = audit_status2;
        AUDIT_STATUS audit_status3 = new AUDIT_STATUS("SUCCESS", 2, 3L);
        SUCCESS = audit_status3;
        AUDIT_STATUS[] audit_statusArr = {audit_status, audit_status2, audit_status3};
        $VALUES = audit_statusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(audit_statusArr);
    }

    public static AUDIT_STATUS valueOf(String str) {
        return (AUDIT_STATUS) Enum.valueOf(AUDIT_STATUS.class, str);
    }

    public AUDIT_STATUS(String str, int i, long j) {
        this.value = j;
    }
}
