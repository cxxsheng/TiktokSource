package com.bytedance.android.live.broadcast.api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class SpeedTestResult {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SpeedTestResult[] $VALUES;
    public static final SpeedTestResult SpeedTestResultQualified;
    public static final SpeedTestResult SpeedTestResultUnknown;
    public static final SpeedTestResult Unqualified;
    public final int value;

    public static EnumEntries<SpeedTestResult> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static SpeedTestResult[] values() {
        return (SpeedTestResult[]) $VALUES.clone();
    }

    static {
        SpeedTestResult speedTestResult = new SpeedTestResult("SpeedTestResultUnknown", 0, 0);
        SpeedTestResultUnknown = speedTestResult;
        SpeedTestResult speedTestResult2 = new SpeedTestResult("SpeedTestResultQualified", 1, 1);
        SpeedTestResultQualified = speedTestResult2;
        SpeedTestResult speedTestResult3 = new SpeedTestResult("Unqualified", 2, 2);
        Unqualified = speedTestResult3;
        SpeedTestResult[] speedTestResultArr = {speedTestResult, speedTestResult2, speedTestResult3};
        $VALUES = speedTestResultArr;
        $ENTRIES = EnumEntriesKt.enumEntries(speedTestResultArr);
    }

    public static SpeedTestResult valueOf(String str) {
        return (SpeedTestResult) Enum.valueOf(SpeedTestResult.class, str);
    }

    public SpeedTestResult(String str, int i, int i2) {
        this.value = i2;
    }
}
