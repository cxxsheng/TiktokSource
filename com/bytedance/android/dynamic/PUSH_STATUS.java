package com.bytedance.android.dynamic;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PUSH_STATUS {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PUSH_STATUS[] $VALUES;
    public static final PUSH_STATUS NOT_FOLLOWING;
    public static final PUSH_STATUS NOT_PUSH;
    public static final PUSH_STATUS PERSONALIZED_PUSH;
    public static final PUSH_STATUS PUSH_ALL;
    public final long value;

    public static EnumEntries<PUSH_STATUS> getEntries() {
        return $ENTRIES;
    }

    public final long getValue() {
        return this.value;
    }

    public static PUSH_STATUS[] values() {
        return (PUSH_STATUS[]) $VALUES.clone();
    }

    static {
        PUSH_STATUS push_status = new PUSH_STATUS("NOT_FOLLOWING", 0, 0L);
        NOT_FOLLOWING = push_status;
        PUSH_STATUS push_status2 = new PUSH_STATUS("PUSH_ALL", 1, 1L);
        PUSH_ALL = push_status2;
        PUSH_STATUS push_status3 = new PUSH_STATUS("PERSONALIZED_PUSH", 2, 2L);
        PERSONALIZED_PUSH = push_status3;
        PUSH_STATUS push_status4 = new PUSH_STATUS("NOT_PUSH", 3, 3L);
        NOT_PUSH = push_status4;
        PUSH_STATUS[] push_statusArr = {push_status, push_status2, push_status3, push_status4};
        $VALUES = push_statusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(push_statusArr);
    }

    public static PUSH_STATUS valueOf(String str) {
        return (PUSH_STATUS) Enum.valueOf(PUSH_STATUS.class, str);
    }

    public PUSH_STATUS(String str, int i, long j) {
        this.value = j;
    }
}
