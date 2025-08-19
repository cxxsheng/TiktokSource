package com.bytedance.android.live.recharge.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class NoPasswordFansConfigType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NoPasswordFansConfigType[] $VALUES;
    public static final NoPasswordFansConfigType TYPE_AUTO_SEND_PANEL_LIGHT_BOARD;
    public static final NoPasswordFansConfigType TYPE_DEFAULT;
    public static final NoPasswordFansConfigType TYPE_PAY_AND_JOIN;
    public final int value;

    public static EnumEntries<NoPasswordFansConfigType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static NoPasswordFansConfigType[] values() {
        return (NoPasswordFansConfigType[]) $VALUES.clone();
    }

    static {
        NoPasswordFansConfigType noPasswordFansConfigType = new NoPasswordFansConfigType("TYPE_DEFAULT", 0, 0);
        TYPE_DEFAULT = noPasswordFansConfigType;
        NoPasswordFansConfigType noPasswordFansConfigType2 = new NoPasswordFansConfigType("TYPE_PAY_AND_JOIN", 1, 1);
        TYPE_PAY_AND_JOIN = noPasswordFansConfigType2;
        NoPasswordFansConfigType noPasswordFansConfigType3 = new NoPasswordFansConfigType("TYPE_AUTO_SEND_PANEL_LIGHT_BOARD", 2, 2);
        TYPE_AUTO_SEND_PANEL_LIGHT_BOARD = noPasswordFansConfigType3;
        NoPasswordFansConfigType[] noPasswordFansConfigTypeArr = {noPasswordFansConfigType, noPasswordFansConfigType2, noPasswordFansConfigType3};
        $VALUES = noPasswordFansConfigTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(noPasswordFansConfigTypeArr);
    }

    public static NoPasswordFansConfigType valueOf(String str) {
        return (NoPasswordFansConfigType) Enum.valueOf(NoPasswordFansConfigType.class, str);
    }

    public NoPasswordFansConfigType(String str, int i, int i2) {
        this.value = i2;
    }
}
