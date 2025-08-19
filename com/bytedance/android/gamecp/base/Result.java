package com.bytedance.android.gamecp.base;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class Result {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Result[] $VALUES;
    public static final Result FAIL;
    public static final Result SUCCESS;
    public final int value;

    public static EnumEntries<Result> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static Result[] values() {
        return (Result[]) $VALUES.clone();
    }

    static {
        Result result = new Result("SUCCESS", 0, 1);
        SUCCESS = result;
        Result result2 = new Result("FAIL", 1, 0);
        FAIL = result2;
        Result[] resultArr = {result, result2};
        $VALUES = resultArr;
        $ENTRIES = EnumEntriesKt.enumEntries(resultArr);
    }

    public static Result valueOf(String str) {
        return (Result) Enum.valueOf(Result.class, str);
    }

    public Result(String str, int i, int i2) {
        this.value = i2;
    }
}
