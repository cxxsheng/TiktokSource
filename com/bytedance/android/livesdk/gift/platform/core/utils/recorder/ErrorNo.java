package com.bytedance.android.livesdk.gift.platform.core.utils.recorder;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class ErrorNo {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ErrorNo[] $VALUES;
    public static final ErrorNo CONSUME_TIMEOUT;
    public static final ErrorNo NORMAL_ERROR;
    public static final ErrorNo NO_CONSUMER;
    public static final ErrorNo OBJECT_NULL;
    public static final ErrorNo POLICY_ERROR;
    public static final ErrorNo RESOURCE_ERROR;
    public int errCode;

    public static EnumEntries<ErrorNo> getEntries() {
        return $ENTRIES;
    }

    public final int getErrCode() {
        return this.errCode;
    }

    public static ErrorNo[] values() {
        return (ErrorNo[]) $VALUES.clone();
    }

    static {
        ErrorNo errorNo = new ErrorNo("NORMAL_ERROR", 0, 300001);
        NORMAL_ERROR = errorNo;
        ErrorNo errorNo2 = new ErrorNo("POLICY_ERROR", 1, 300002);
        POLICY_ERROR = errorNo2;
        ErrorNo errorNo3 = new ErrorNo("CONSUME_TIMEOUT", 2, 400001);
        CONSUME_TIMEOUT = errorNo3;
        ErrorNo errorNo4 = new ErrorNo("OBJECT_NULL", 3, 400002);
        OBJECT_NULL = errorNo4;
        ErrorNo errorNo5 = new ErrorNo("NO_CONSUMER", 4, 400003);
        NO_CONSUMER = errorNo5;
        ErrorNo errorNo6 = new ErrorNo("RESOURCE_ERROR", 5, 400004);
        RESOURCE_ERROR = errorNo6;
        ErrorNo[] errorNoArr = {errorNo, errorNo2, errorNo3, errorNo4, errorNo5, errorNo6};
        $VALUES = errorNoArr;
        $ENTRIES = EnumEntriesKt.enumEntries(errorNoArr);
    }

    public final void setErrCode(int i) {
        this.errCode = i;
    }

    public static ErrorNo valueOf(String str) {
        return (ErrorNo) Enum.valueOf(ErrorNo.class, str);
    }

    public ErrorNo(String str, int i, int i2) {
        this.errCode = i2;
    }
}
