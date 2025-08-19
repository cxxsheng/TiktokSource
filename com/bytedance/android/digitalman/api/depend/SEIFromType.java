package com.bytedance.android.digitalman.api.depend;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes32.dex */
public final class SEIFromType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SEIFromType[] $VALUES;
    public static final SEIFromType DHMan;
    public static final SEIFromType Server;

    public static EnumEntries<SEIFromType> getEntries() {
        return $ENTRIES;
    }

    public static SEIFromType[] values() {
        return (SEIFromType[]) $VALUES.clone();
    }

    static {
        SEIFromType sEIFromType = new SEIFromType("DHMan", 0);
        DHMan = sEIFromType;
        SEIFromType sEIFromType2 = new SEIFromType("Server", 1);
        Server = sEIFromType2;
        SEIFromType[] sEIFromTypeArr = {sEIFromType, sEIFromType2};
        $VALUES = sEIFromTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sEIFromTypeArr);
    }

    public static SEIFromType valueOf(String str) {
        return (SEIFromType) Enum.valueOf(SEIFromType.class, str);
    }

    public SEIFromType(String str, int i) {
    }
}
