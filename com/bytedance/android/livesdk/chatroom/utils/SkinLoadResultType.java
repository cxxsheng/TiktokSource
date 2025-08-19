package com.bytedance.android.livesdk.chatroom.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class SkinLoadResultType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SkinLoadResultType[] $VALUES;
    public static final SkinLoadResultType END;
    public static final SkinLoadResultType ERROR;
    public static final SkinLoadResultType START;
    public static final SkinLoadResultType SUCCESS;

    public static EnumEntries<SkinLoadResultType> getEntries() {
        return $ENTRIES;
    }

    public static SkinLoadResultType[] values() {
        return (SkinLoadResultType[]) $VALUES.clone();
    }

    static {
        SkinLoadResultType skinLoadResultType = new SkinLoadResultType("START", 0);
        START = skinLoadResultType;
        SkinLoadResultType skinLoadResultType2 = new SkinLoadResultType("SUCCESS", 1);
        SUCCESS = skinLoadResultType2;
        SkinLoadResultType skinLoadResultType3 = new SkinLoadResultType("ERROR", 2);
        ERROR = skinLoadResultType3;
        SkinLoadResultType skinLoadResultType4 = new SkinLoadResultType("END", 3);
        END = skinLoadResultType4;
        SkinLoadResultType[] skinLoadResultTypeArr = {skinLoadResultType, skinLoadResultType2, skinLoadResultType3, skinLoadResultType4};
        $VALUES = skinLoadResultTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(skinLoadResultTypeArr);
    }

    public static SkinLoadResultType valueOf(String str) {
        return (SkinLoadResultType) Enum.valueOf(SkinLoadResultType.class, str);
    }

    public SkinLoadResultType(String str, int i) {
    }
}
