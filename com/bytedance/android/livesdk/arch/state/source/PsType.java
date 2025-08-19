package com.bytedance.android.livesdk.arch.state.source;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class PsType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PsType[] $VALUES;
    public static final PsType DispatchMsg;
    public static final PsType EnterRoomDataFilter;
    public static final PsType Unknown;

    public static EnumEntries<PsType> getEntries() {
        return $ENTRIES;
    }

    public static PsType[] values() {
        return (PsType[]) $VALUES.clone();
    }

    static {
        PsType psType = new PsType("Unknown", 0);
        Unknown = psType;
        PsType psType2 = new PsType("EnterRoomDataFilter", 1);
        EnterRoomDataFilter = psType2;
        PsType psType3 = new PsType("DispatchMsg", 2);
        DispatchMsg = psType3;
        PsType[] psTypeArr = {psType, psType2, psType3};
        $VALUES = psTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(psTypeArr);
    }

    public static PsType valueOf(String str) {
        return (PsType) Enum.valueOf(PsType.class, str);
    }

    public PsType(String str, int i) {
    }
}
