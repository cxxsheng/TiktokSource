package cn.everphoto.onekey;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class ErrorCode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ErrorCode[] $VALUES;
    public static final ErrorCode DOWNLOAD_SOURCE_ERROR;
    public static final ErrorCode DOWNLOAD_TEMPLATE_ERROR;
    public static final ErrorCode LOADING_ON_BACK_PRESS;
    public static final ErrorCode OTHER_ERROR;
    public static final ErrorCode PREPARE_MATERIALS_ERROR;
    public static final ErrorCode RECOMMEND_BIM_ERROR;
    public static final ErrorCode RECOMMEND_TEMPLATE_EMPTY;
    public static final ErrorCode RECOMMEND_TEMPLATE_ERROR;
    public static final ErrorCode SUCCESS;
    public final int value;

    public static EnumEntries<ErrorCode> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ErrorCode[] values() {
        return (ErrorCode[]) $VALUES.clone();
    }

    static {
        ErrorCode errorCode = new ErrorCode("SUCCESS", 0, 0);
        SUCCESS = errorCode;
        ErrorCode errorCode2 = new ErrorCode("RECOMMEND_BIM_ERROR", 1, -101);
        RECOMMEND_BIM_ERROR = errorCode2;
        ErrorCode errorCode3 = new ErrorCode("RECOMMEND_TEMPLATE_ERROR", 2, -102);
        RECOMMEND_TEMPLATE_ERROR = errorCode3;
        ErrorCode errorCode4 = new ErrorCode("RECOMMEND_TEMPLATE_EMPTY", 3, -103);
        RECOMMEND_TEMPLATE_EMPTY = errorCode4;
        ErrorCode errorCode5 = new ErrorCode("DOWNLOAD_TEMPLATE_ERROR", 4, -104);
        DOWNLOAD_TEMPLATE_ERROR = errorCode5;
        ErrorCode errorCode6 = new ErrorCode("DOWNLOAD_SOURCE_ERROR", 5, -105);
        DOWNLOAD_SOURCE_ERROR = errorCode6;
        ErrorCode errorCode7 = new ErrorCode("PREPARE_MATERIALS_ERROR", 6, -106);
        PREPARE_MATERIALS_ERROR = errorCode7;
        ErrorCode errorCode8 = new ErrorCode("LOADING_ON_BACK_PRESS", 7, -107);
        LOADING_ON_BACK_PRESS = errorCode8;
        ErrorCode errorCode9 = new ErrorCode("OTHER_ERROR", 8, -200);
        OTHER_ERROR = errorCode9;
        ErrorCode[] errorCodeArr = {errorCode, errorCode2, errorCode3, errorCode4, errorCode5, errorCode6, errorCode7, errorCode8, errorCode9};
        $VALUES = errorCodeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(errorCodeArr);
    }

    public static ErrorCode valueOf(String str) {
        return (ErrorCode) Enum.valueOf(ErrorCode.class, str);
    }

    public ErrorCode(String str, int i, int i2) {
        this.value = i2;
    }
}
