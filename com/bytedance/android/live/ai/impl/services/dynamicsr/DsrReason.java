package com.bytedance.android.live.ai.impl.services.dynamicsr;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class DsrReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DsrReason[] $VALUES;
    public static final DsrReason AI_ERROR;
    public static final DsrReason AI_SKIP;
    public static final DsrReason AI_SUCCESS;
    public static final DsrReason CACHE;
    public static final DsrReason TIME_LIMIT;
    public final int code;

    public static EnumEntries<DsrReason> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static DsrReason[] values() {
        return (DsrReason[]) $VALUES.clone();
    }

    static {
        DsrReason dsrReason = new DsrReason("AI_SUCCESS", 0, 0);
        AI_SUCCESS = dsrReason;
        DsrReason dsrReason2 = new DsrReason("AI_SKIP", 1, 1);
        AI_SKIP = dsrReason2;
        DsrReason dsrReason3 = new DsrReason("AI_ERROR", 2, 2);
        AI_ERROR = dsrReason3;
        DsrReason dsrReason4 = new DsrReason("TIME_LIMIT", 3, 3);
        TIME_LIMIT = dsrReason4;
        DsrReason dsrReason5 = new DsrReason("CACHE", 4, 4);
        CACHE = dsrReason5;
        DsrReason[] dsrReasonArr = {dsrReason, dsrReason2, dsrReason3, dsrReason4, dsrReason5};
        $VALUES = dsrReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dsrReasonArr);
    }

    public static DsrReason valueOf(String str) {
        return (DsrReason) Enum.valueOf(DsrReason.class, str);
    }

    public DsrReason(String str, int i, int i2) {
        this.code = i2;
    }
}
