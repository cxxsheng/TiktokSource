package com.bytedance.android.live.revlink.impl.mergepk.pkbase;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PKBizType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PKBizType[] $VALUES;
    public static final PKBizType ClassicDouble;
    public static final PKBizType ClassicMulti;

    public static EnumEntries<PKBizType> getEntries() {
        return $ENTRIES;
    }

    public static PKBizType[] values() {
        return (PKBizType[]) $VALUES.clone();
    }

    static {
        PKBizType pKBizType = new PKBizType("ClassicDouble", 0);
        ClassicDouble = pKBizType;
        PKBizType pKBizType2 = new PKBizType("ClassicMulti", 1);
        ClassicMulti = pKBizType2;
        PKBizType[] pKBizTypeArr = {pKBizType, pKBizType2};
        $VALUES = pKBizTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pKBizTypeArr);
    }

    public static PKBizType valueOf(String str) {
        return (PKBizType) Enum.valueOf(PKBizType.class, str);
    }

    public PKBizType(String str, int i) {
    }
}
