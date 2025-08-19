package com.bytedance.android.gamecp.business.download.predownload;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class ResQueryReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ResQueryReason[] $VALUES;
    public static final ResQueryReason REASON_FILE_UN_DOWNLOAD;
    public static final ResQueryReason REASON_FILE_UN_EXIST;
    public static final ResQueryReason REASON_GET_DOWNLOAD_INFO;
    public static final ResQueryReason REASON_GET_FILE_URI_FAIL;
    public static final ResQueryReason REASON_PARAMS_FAIL;
    public static final ResQueryReason REASON_SUC;
    public int failureCode;

    public static EnumEntries<ResQueryReason> getEntries() {
        return $ENTRIES;
    }

    public final int getFailureCode() {
        return this.failureCode;
    }

    public static ResQueryReason[] values() {
        return (ResQueryReason[]) $VALUES.clone();
    }

    static {
        ResQueryReason resQueryReason = new ResQueryReason("REASON_SUC", 0, 0);
        REASON_SUC = resQueryReason;
        ResQueryReason resQueryReason2 = new ResQueryReason("REASON_PARAMS_FAIL", 1, -1);
        REASON_PARAMS_FAIL = resQueryReason2;
        ResQueryReason resQueryReason3 = new ResQueryReason("REASON_GET_DOWNLOAD_INFO", 2, -2);
        REASON_GET_DOWNLOAD_INFO = resQueryReason3;
        ResQueryReason resQueryReason4 = new ResQueryReason("REASON_FILE_UN_EXIST", 3, -3);
        REASON_FILE_UN_EXIST = resQueryReason4;
        ResQueryReason resQueryReason5 = new ResQueryReason("REASON_GET_FILE_URI_FAIL", 4, -4);
        REASON_GET_FILE_URI_FAIL = resQueryReason5;
        ResQueryReason resQueryReason6 = new ResQueryReason("REASON_FILE_UN_DOWNLOAD", 5, -5);
        REASON_FILE_UN_DOWNLOAD = resQueryReason6;
        ResQueryReason[] resQueryReasonArr = {resQueryReason, resQueryReason2, resQueryReason3, resQueryReason4, resQueryReason5, resQueryReason6};
        $VALUES = resQueryReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(resQueryReasonArr);
    }

    public final void setFailureCode(int i) {
        this.failureCode = i;
    }

    public static ResQueryReason valueOf(String str) {
        return (ResQueryReason) Enum.valueOf(ResQueryReason.class, str);
    }

    public ResQueryReason(String str, int i, int i2) {
        this.failureCode = i2;
    }
}
