package com.bytedance.android.ec.store.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class ErrorCode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ErrorCode[] $VALUES;
    public static final ErrorCode ERROR_CODE_LOAD_SCHEMA;
    public static final ErrorCode HYBRID_BUNDLE_URL_EMPTY;
    public static final ErrorCode HYBRID_DATA_EMPTY;
    public static final ErrorCode NATIVE_COMMON;
    public final int code;

    public static EnumEntries<ErrorCode> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static ErrorCode[] values() {
        return (ErrorCode[]) $VALUES.clone();
    }

    static {
        ErrorCode errorCode = new ErrorCode("ERROR_CODE_LOAD_SCHEMA", 0, 201);
        ERROR_CODE_LOAD_SCHEMA = errorCode;
        ErrorCode errorCode2 = new ErrorCode("NATIVE_COMMON", 1, 301);
        NATIVE_COMMON = errorCode2;
        ErrorCode errorCode3 = new ErrorCode("HYBRID_BUNDLE_URL_EMPTY", 2, 401);
        HYBRID_BUNDLE_URL_EMPTY = errorCode3;
        ErrorCode errorCode4 = new ErrorCode("HYBRID_DATA_EMPTY", 3, 402);
        HYBRID_DATA_EMPTY = errorCode4;
        ErrorCode[] errorCodeArr = {errorCode, errorCode2, errorCode3, errorCode4};
        $VALUES = errorCodeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(errorCodeArr);
    }

    public static ErrorCode valueOf(String str) {
        return (ErrorCode) Enum.valueOf(ErrorCode.class, str);
    }

    public ErrorCode(String str, int i, int i2) {
        this.code = i2;
    }
}
