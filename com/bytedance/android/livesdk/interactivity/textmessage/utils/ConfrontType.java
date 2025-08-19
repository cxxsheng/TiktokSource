package com.bytedance.android.livesdk.interactivity.textmessage.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ConfrontType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ConfrontType[] $VALUES;
    public static final ConfrontType GuestGroup;
    public static final ConfrontType MainGroup;
    public static final ConfrontType UnknownGroup;
    public final int id;

    public static EnumEntries<ConfrontType> getEntries() {
        return $ENTRIES;
    }

    public final int getId() {
        return this.id;
    }

    public static ConfrontType[] values() {
        return (ConfrontType[]) $VALUES.clone();
    }

    static {
        ConfrontType confrontType = new ConfrontType("UnknownGroup", 0, 0);
        UnknownGroup = confrontType;
        ConfrontType confrontType2 = new ConfrontType("MainGroup", 1, 1);
        MainGroup = confrontType2;
        ConfrontType confrontType3 = new ConfrontType("GuestGroup", 2, 2);
        GuestGroup = confrontType3;
        ConfrontType[] confrontTypeArr = {confrontType, confrontType2, confrontType3};
        $VALUES = confrontTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(confrontTypeArr);
    }

    public static ConfrontType valueOf(String str) {
        return (ConfrontType) Enum.valueOf(ConfrontType.class, str);
    }

    public ConfrontType(String str, int i, int i2) {
        this.id = i2;
    }
}
