package com.bytedance.android.live.broadcast.api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class VerifyResultEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VerifyResultEnum[] $VALUES;
    public static final VerifyResultEnum VerifyResultFailed;
    public static final VerifyResultEnum VerifyResultSuccess;
    public static final VerifyResultEnum VerifyResultUnknown;
    public final int value;

    public static EnumEntries<VerifyResultEnum> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static VerifyResultEnum[] values() {
        return (VerifyResultEnum[]) $VALUES.clone();
    }

    static {
        VerifyResultEnum verifyResultEnum = new VerifyResultEnum("VerifyResultUnknown", 0, 0);
        VerifyResultUnknown = verifyResultEnum;
        VerifyResultEnum verifyResultEnum2 = new VerifyResultEnum("VerifyResultSuccess", 1, 1);
        VerifyResultSuccess = verifyResultEnum2;
        VerifyResultEnum verifyResultEnum3 = new VerifyResultEnum("VerifyResultFailed", 2, 2);
        VerifyResultFailed = verifyResultEnum3;
        VerifyResultEnum[] verifyResultEnumArr = {verifyResultEnum, verifyResultEnum2, verifyResultEnum3};
        $VALUES = verifyResultEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(verifyResultEnumArr);
    }

    public static VerifyResultEnum valueOf(String str) {
        return (VerifyResultEnum) Enum.valueOf(VerifyResultEnum.class, str);
    }

    public VerifyResultEnum(String str, int i, int i2) {
        this.value = i2;
    }
}
