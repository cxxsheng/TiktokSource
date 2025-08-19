package com.bytedance.android.hook.window.report;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class ErrorType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ErrorType[] $VALUES;
    public static final ErrorType HookCompatFail;
    public static final ErrorType HookExceptionThrow;
    public static final ErrorType Unknow;

    public static EnumEntries<ErrorType> getEntries() {
        return $ENTRIES;
    }

    public static ErrorType[] values() {
        return (ErrorType[]) $VALUES.clone();
    }

    static {
        ErrorType errorType = new ErrorType("Unknow", 0);
        Unknow = errorType;
        ErrorType errorType2 = new ErrorType("HookExceptionThrow", 1);
        HookExceptionThrow = errorType2;
        ErrorType errorType3 = new ErrorType("HookCompatFail", 2);
        HookCompatFail = errorType3;
        ErrorType[] errorTypeArr = {errorType, errorType2, errorType3};
        $VALUES = errorTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(errorTypeArr);
    }

    public static ErrorType valueOf(String str) {
        return (ErrorType) Enum.valueOf(ErrorType.class, str);
    }

    public ErrorType(String str, int i) {
    }
}
