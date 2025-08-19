package com.bytedance.android.live.room.api.messagewindow.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class CommonCardConstant$Result {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CommonCardConstant$Result[] $VALUES;
    public static final CommonCardConstant$Result FAIL;
    public static final CommonCardConstant$Result SUCCESS;
    public final int value;

    public static EnumEntries<CommonCardConstant$Result> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static CommonCardConstant$Result[] values() {
        return (CommonCardConstant$Result[]) $VALUES.clone();
    }

    static {
        CommonCardConstant$Result commonCardConstant$Result = new CommonCardConstant$Result("FAIL", 0, 0);
        FAIL = commonCardConstant$Result;
        CommonCardConstant$Result commonCardConstant$Result2 = new CommonCardConstant$Result("SUCCESS", 1, 1);
        SUCCESS = commonCardConstant$Result2;
        CommonCardConstant$Result[] commonCardConstant$ResultArr = {commonCardConstant$Result, commonCardConstant$Result2};
        $VALUES = commonCardConstant$ResultArr;
        $ENTRIES = EnumEntriesKt.enumEntries(commonCardConstant$ResultArr);
    }

    public static CommonCardConstant$Result valueOf(String str) {
        return (CommonCardConstant$Result) Enum.valueOf(CommonCardConstant$Result.class, str);
    }

    public CommonCardConstant$Result(String str, int i, int i2) {
        this.value = i2;
    }
}
