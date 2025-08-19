package com.bytedance.android.live.openplatform.impl.miniappanchor.api.response;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class CheckSellingPointRejectType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CheckSellingPointRejectType[] $VALUES;
    public static final CheckSellingPointRejectType FREQUENCY_LIMIT;
    public static final CheckSellingPointRejectType SENSITIVE_WORDS;
    public static final CheckSellingPointRejectType UNKNOWN;

    public static EnumEntries<CheckSellingPointRejectType> getEntries() {
        return $ENTRIES;
    }

    public static CheckSellingPointRejectType[] values() {
        return (CheckSellingPointRejectType[]) $VALUES.clone();
    }

    static {
        CheckSellingPointRejectType checkSellingPointRejectType = new CheckSellingPointRejectType("UNKNOWN", 0);
        UNKNOWN = checkSellingPointRejectType;
        CheckSellingPointRejectType checkSellingPointRejectType2 = new CheckSellingPointRejectType("SENSITIVE_WORDS", 1);
        SENSITIVE_WORDS = checkSellingPointRejectType2;
        CheckSellingPointRejectType checkSellingPointRejectType3 = new CheckSellingPointRejectType("FREQUENCY_LIMIT", 2);
        FREQUENCY_LIMIT = checkSellingPointRejectType3;
        CheckSellingPointRejectType[] checkSellingPointRejectTypeArr = {checkSellingPointRejectType, checkSellingPointRejectType2, checkSellingPointRejectType3};
        $VALUES = checkSellingPointRejectTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(checkSellingPointRejectTypeArr);
    }

    public static CheckSellingPointRejectType valueOf(String str) {
        return (CheckSellingPointRejectType) Enum.valueOf(CheckSellingPointRejectType.class, str);
    }

    public CheckSellingPointRejectType(String str, int i) {
    }
}
