package com.bytedance.android.blender.base.core.network.prefetch;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class DslFetchResult {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DslFetchResult[] $VALUES;
    public static final DslFetchResult ERROR;
    public static final DslFetchResult SUCCESS;
    public final int value;

    public static EnumEntries<DslFetchResult> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static DslFetchResult[] values() {
        return (DslFetchResult[]) $VALUES.clone();
    }

    static {
        DslFetchResult dslFetchResult = new DslFetchResult("SUCCESS", 0, 1);
        SUCCESS = dslFetchResult;
        DslFetchResult dslFetchResult2 = new DslFetchResult("ERROR", 1, 0);
        ERROR = dslFetchResult2;
        DslFetchResult[] dslFetchResultArr = {dslFetchResult, dslFetchResult2};
        $VALUES = dslFetchResultArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dslFetchResultArr);
    }

    public static DslFetchResult valueOf(String str) {
        return (DslFetchResult) Enum.valueOf(DslFetchResult.class, str);
    }

    public DslFetchResult(String str, int i, int i2) {
        this.value = i2;
    }
}
