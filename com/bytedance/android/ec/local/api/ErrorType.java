package com.bytedance.android.ec.local.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class ErrorType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ErrorType[] $VALUES;
    public static final ErrorType DEFAULT;
    public static final ErrorType ERROR;
    public static final ErrorType NOTIFY;
    public static final ErrorType WARING;
    public final int value;

    public static EnumEntries<ErrorType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ErrorType[] values() {
        return (ErrorType[]) $VALUES.clone();
    }

    static {
        ErrorType errorType = new ErrorType("ERROR", 0, 2);
        ERROR = errorType;
        ErrorType errorType2 = new ErrorType("WARING", 1, 1);
        WARING = errorType2;
        ErrorType errorType3 = new ErrorType("NOTIFY", 2, 0);
        NOTIFY = errorType3;
        ErrorType errorType4 = new ErrorType("DEFAULT", 3, -1);
        DEFAULT = errorType4;
        ErrorType[] errorTypeArr = {errorType, errorType2, errorType3, errorType4};
        $VALUES = errorTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(errorTypeArr);
    }

    public static ErrorType valueOf(String str) {
        return (ErrorType) Enum.valueOf(ErrorType.class, str);
    }

    public ErrorType(String str, int i, int i2) {
        this.value = i2;
    }
}
