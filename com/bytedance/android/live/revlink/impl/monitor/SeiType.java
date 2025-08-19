package com.bytedance.android.live.revlink.impl.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class SeiType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SeiType[] $VALUES;
    public static final SeiType BeforeCreate;
    public static final SeiType FirstSei;
    public static final SeiType NormalSei;

    public static EnumEntries<SeiType> getEntries() {
        return $ENTRIES;
    }

    public static SeiType[] values() {
        return (SeiType[]) $VALUES.clone();
    }

    static {
        SeiType seiType = new SeiType("FirstSei", 0);
        FirstSei = seiType;
        SeiType seiType2 = new SeiType("NormalSei", 1);
        NormalSei = seiType2;
        SeiType seiType3 = new SeiType("BeforeCreate", 2);
        BeforeCreate = seiType3;
        SeiType[] seiTypeArr = {seiType, seiType2, seiType3};
        $VALUES = seiTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(seiTypeArr);
    }

    public static SeiType valueOf(String str) {
        return (SeiType) Enum.valueOf(SeiType.class, str);
    }

    public SeiType(String str, int i) {
    }
}
