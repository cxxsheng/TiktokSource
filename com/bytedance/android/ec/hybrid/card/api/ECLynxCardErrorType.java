package com.bytedance.android.ec.hybrid.card.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class ECLynxCardErrorType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ECLynxCardErrorType[] $VALUES;
    public static final ECLynxCardErrorType FAILED;
    public static final ECLynxCardErrorType TIMEOUT;

    public static EnumEntries<ECLynxCardErrorType> getEntries() {
        return $ENTRIES;
    }

    public static ECLynxCardErrorType[] values() {
        return (ECLynxCardErrorType[]) $VALUES.clone();
    }

    static {
        ECLynxCardErrorType eCLynxCardErrorType = new ECLynxCardErrorType("FAILED", 0);
        FAILED = eCLynxCardErrorType;
        ECLynxCardErrorType eCLynxCardErrorType2 = new ECLynxCardErrorType("TIMEOUT", 1);
        TIMEOUT = eCLynxCardErrorType2;
        ECLynxCardErrorType[] eCLynxCardErrorTypeArr = {eCLynxCardErrorType, eCLynxCardErrorType2};
        $VALUES = eCLynxCardErrorTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(eCLynxCardErrorTypeArr);
    }

    public static ECLynxCardErrorType valueOf(String str) {
        return (ECLynxCardErrorType) Enum.valueOf(ECLynxCardErrorType.class, str);
    }

    public ECLynxCardErrorType(String str, int i) {
    }
}
