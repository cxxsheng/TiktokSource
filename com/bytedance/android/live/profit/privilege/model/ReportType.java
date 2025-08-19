package com.bytedance.android.live.profit.privilege.model;

import X.C1642970skO;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class ReportType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ReportType[] $VALUES;
    public static final C1642970skO Companion;
    public static final ReportType MULTI_SHOT;
    public static final ReportType SINGLE_SHOT;
    public static final ReportType Unknown;
    public final long value;

    public static EnumEntries<ReportType> getEntries() {
        return $ENTRIES;
    }

    public final long getValue() {
        return this.value;
    }

    public static ReportType[] values() {
        return (ReportType[]) $VALUES.clone();
    }

    static {
        ReportType reportType = new ReportType("Unknown", 0, -1L);
        Unknown = reportType;
        ReportType reportType2 = new ReportType("SINGLE_SHOT", 1, 0L);
        SINGLE_SHOT = reportType2;
        ReportType reportType3 = new ReportType("MULTI_SHOT", 2, 1L);
        MULTI_SHOT = reportType3;
        ReportType[] reportTypeArr = {reportType, reportType2, reportType3};
        $VALUES = reportTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(reportTypeArr);
        Companion = new C1642970skO();
    }

    public static ReportType valueOf(String str) {
        return (ReportType) Enum.valueOf(ReportType.class, str);
    }

    public ReportType(String str, int i, long j) {
        this.value = j;
    }
}
