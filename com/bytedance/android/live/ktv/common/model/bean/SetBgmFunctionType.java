package com.bytedance.android.live.ktv.common.model.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes51.dex */
public final class SetBgmFunctionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SetBgmFunctionType[] $VALUES;
    public static final SetBgmFunctionType KSONG;
    public static final SetBgmFunctionType MULTI_KTV;
    public static final SetBgmFunctionType PREVIEW_SONGS;

    public static EnumEntries<SetBgmFunctionType> getEntries() {
        return $ENTRIES;
    }

    public static SetBgmFunctionType[] values() {
        return (SetBgmFunctionType[]) $VALUES.clone();
    }

    static {
        SetBgmFunctionType setBgmFunctionType = new SetBgmFunctionType("KSONG", 0);
        KSONG = setBgmFunctionType;
        SetBgmFunctionType setBgmFunctionType2 = new SetBgmFunctionType("MULTI_KTV", 1);
        MULTI_KTV = setBgmFunctionType2;
        SetBgmFunctionType setBgmFunctionType3 = new SetBgmFunctionType("PREVIEW_SONGS", 2);
        PREVIEW_SONGS = setBgmFunctionType3;
        SetBgmFunctionType[] setBgmFunctionTypeArr = {setBgmFunctionType, setBgmFunctionType2, setBgmFunctionType3};
        $VALUES = setBgmFunctionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(setBgmFunctionTypeArr);
    }

    public static SetBgmFunctionType valueOf(String str) {
        return (SetBgmFunctionType) Enum.valueOf(SetBgmFunctionType.class, str);
    }

    public SetBgmFunctionType(String str, int i) {
    }
}
