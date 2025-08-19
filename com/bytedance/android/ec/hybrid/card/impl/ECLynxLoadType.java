package com.bytedance.android.ec.hybrid.card.impl;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class ECLynxLoadType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ECLynxLoadType[] $VALUES;
    public static final ECLynxLoadType DEFAULT;
    public static final ECLynxLoadType PRE_CREATE_VIEW;
    public static final ECLynxLoadType PRE_LOAD;

    public static EnumEntries<ECLynxLoadType> getEntries() {
        return $ENTRIES;
    }

    public static ECLynxLoadType[] values() {
        return (ECLynxLoadType[]) $VALUES.clone();
    }

    static {
        ECLynxLoadType eCLynxLoadType = new ECLynxLoadType("DEFAULT", 0);
        DEFAULT = eCLynxLoadType;
        ECLynxLoadType eCLynxLoadType2 = new ECLynxLoadType("PRE_CREATE_VIEW", 1);
        PRE_CREATE_VIEW = eCLynxLoadType2;
        ECLynxLoadType eCLynxLoadType3 = new ECLynxLoadType("PRE_LOAD", 2);
        PRE_LOAD = eCLynxLoadType3;
        ECLynxLoadType[] eCLynxLoadTypeArr = {eCLynxLoadType, eCLynxLoadType2, eCLynxLoadType3};
        $VALUES = eCLynxLoadTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(eCLynxLoadTypeArr);
    }

    public static ECLynxLoadType valueOf(String str) {
        return (ECLynxLoadType) Enum.valueOf(ECLynxLoadType.class, str);
    }

    public ECLynxLoadType(String str, int i) {
    }
}
