package com.bytedance.android.live.broadcast.widget;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class TestStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TestStatus[] $VALUES;
    public static final TestStatus FAILED;
    public static final TestStatus LOADING;
    public static final TestStatus START;
    public static final TestStatus SUCCESS;

    public static EnumEntries<TestStatus> getEntries() {
        return $ENTRIES;
    }

    public static TestStatus[] values() {
        return (TestStatus[]) $VALUES.clone();
    }

    static {
        TestStatus testStatus = new TestStatus("LOADING", 0);
        LOADING = testStatus;
        TestStatus testStatus2 = new TestStatus("SUCCESS", 1);
        SUCCESS = testStatus2;
        TestStatus testStatus3 = new TestStatus("FAILED", 2);
        FAILED = testStatus3;
        TestStatus testStatus4 = new TestStatus("START", 3);
        START = testStatus4;
        TestStatus[] testStatusArr = {testStatus, testStatus2, testStatus3, testStatus4};
        $VALUES = testStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(testStatusArr);
    }

    public static TestStatus valueOf(String str) {
        return (TestStatus) Enum.valueOf(TestStatus.class, str);
    }

    public TestStatus(String str, int i) {
    }
}
