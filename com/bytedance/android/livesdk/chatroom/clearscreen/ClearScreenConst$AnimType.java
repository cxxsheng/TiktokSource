package com.bytedance.android.livesdk.chatroom.clearscreen;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class ClearScreenConst$AnimType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ClearScreenConst$AnimType[] $VALUES;
    public static final ClearScreenConst$AnimType ALPHA;
    public static final ClearScreenConst$AnimType None;
    public static final ClearScreenConst$AnimType TRANS;
    public final int id;

    public static EnumEntries<ClearScreenConst$AnimType> getEntries() {
        return $ENTRIES;
    }

    public final int getId() {
        return this.id;
    }

    public static ClearScreenConst$AnimType[] values() {
        return (ClearScreenConst$AnimType[]) $VALUES.clone();
    }

    static {
        ClearScreenConst$AnimType clearScreenConst$AnimType = new ClearScreenConst$AnimType("TRANS", 0, 0);
        TRANS = clearScreenConst$AnimType;
        ClearScreenConst$AnimType clearScreenConst$AnimType2 = new ClearScreenConst$AnimType("ALPHA", 1, 1);
        ALPHA = clearScreenConst$AnimType2;
        ClearScreenConst$AnimType clearScreenConst$AnimType3 = new ClearScreenConst$AnimType("None", 2, 2);
        None = clearScreenConst$AnimType3;
        ClearScreenConst$AnimType[] clearScreenConst$AnimTypeArr = {clearScreenConst$AnimType, clearScreenConst$AnimType2, clearScreenConst$AnimType3};
        $VALUES = clearScreenConst$AnimTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(clearScreenConst$AnimTypeArr);
    }

    public static ClearScreenConst$AnimType valueOf(String str) {
        return (ClearScreenConst$AnimType) Enum.valueOf(ClearScreenConst$AnimType.class, str);
    }

    public ClearScreenConst$AnimType(String str, int i, int i2) {
        this.id = i2;
    }
}
