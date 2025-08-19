package com.bytedance.android.ec.core.apt;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class APTNodeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ APTNodeType[] $VALUES;
    public static final APTNodeType DEFAULT;
    public static final APTNodeType DIFF;
    public static final APTNodeType ENTER_PAGE;
    public static final APTNodeType EVENT;
    public static final APTNodeType NETWORK;
    public static final APTNodeType OUTER_SCHEMA;
    public static final APTNodeType QUIT_PAGE;
    public final int value;

    public static EnumEntries<APTNodeType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static APTNodeType[] values() {
        return (APTNodeType[]) $VALUES.clone();
    }

    static {
        APTNodeType aPTNodeType = new APTNodeType("DEFAULT", 0, 0);
        DEFAULT = aPTNodeType;
        APTNodeType aPTNodeType2 = new APTNodeType("ENTER_PAGE", 1, 1);
        ENTER_PAGE = aPTNodeType2;
        APTNodeType aPTNodeType3 = new APTNodeType("QUIT_PAGE", 2, 2);
        QUIT_PAGE = aPTNodeType3;
        APTNodeType aPTNodeType4 = new APTNodeType("NETWORK", 3, 3);
        NETWORK = aPTNodeType4;
        APTNodeType aPTNodeType5 = new APTNodeType("EVENT", 4, 4);
        EVENT = aPTNodeType5;
        APTNodeType aPTNodeType6 = new APTNodeType("OUTER_SCHEMA", 5, 5);
        OUTER_SCHEMA = aPTNodeType6;
        APTNodeType aPTNodeType7 = new APTNodeType("DIFF", 6, 99);
        DIFF = aPTNodeType7;
        APTNodeType[] aPTNodeTypeArr = {aPTNodeType, aPTNodeType2, aPTNodeType3, aPTNodeType4, aPTNodeType5, aPTNodeType6, aPTNodeType7};
        $VALUES = aPTNodeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aPTNodeTypeArr);
    }

    public static APTNodeType valueOf(String str) {
        return (APTNodeType) Enum.valueOf(APTNodeType.class, str);
    }

    public APTNodeType(String str, int i, int i2) {
        this.value = i2;
    }
}
