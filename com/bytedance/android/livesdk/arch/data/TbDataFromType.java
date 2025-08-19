package com.bytedance.android.livesdk.arch.data;

import X.C1623500sEz;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class TbDataFromType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TbDataFromType[] $VALUES;
    public static final C1623500sEz Companion;
    public static final TbDataFromType Direct;
    public static final TbDataFromType DoubleCheckFail;
    public static final TbDataFromType DoubleCheckSuccess;
    public static final TbDataFromType Unknown;
    public final String desc;

    public static EnumEntries<TbDataFromType> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public static TbDataFromType[] values() {
        return (TbDataFromType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0sEz] */
    static {
        TbDataFromType tbDataFromType = new TbDataFromType("Unknown", 0, "Unknown");
        Unknown = tbDataFromType;
        TbDataFromType tbDataFromType2 = new TbDataFromType("Direct", 1, "Direct Load");
        Direct = tbDataFromType2;
        TbDataFromType tbDataFromType3 = new TbDataFromType("DoubleCheckFail", 2, "Double Check Error");
        DoubleCheckFail = tbDataFromType3;
        TbDataFromType tbDataFromType4 = new TbDataFromType("DoubleCheckSuccess", 3, "Double check Success");
        DoubleCheckSuccess = tbDataFromType4;
        TbDataFromType[] tbDataFromTypeArr = {tbDataFromType, tbDataFromType2, tbDataFromType3, tbDataFromType4};
        $VALUES = tbDataFromTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tbDataFromTypeArr);
        Companion = new Object() { // from class: X.0sEz
        };
    }

    public static TbDataFromType valueOf(String str) {
        return (TbDataFromType) Enum.valueOf(TbDataFromType.class, str);
    }

    public TbDataFromType(String str, int i, String str2) {
        this.desc = str2;
    }
}
