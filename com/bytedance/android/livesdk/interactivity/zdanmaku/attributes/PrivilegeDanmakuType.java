package com.bytedance.android.livesdk.interactivity.zdanmaku.attributes;

import X.InterfaceC775090ULw;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PrivilegeDanmakuType implements InterfaceC775090ULw {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PrivilegeDanmakuType[] $VALUES;
    public static final PrivilegeDanmakuType MultiLine;
    public static final PrivilegeDanmakuType SingleLine;

    public static EnumEntries<PrivilegeDanmakuType> getEntries() {
        return $ENTRIES;
    }

    public static PrivilegeDanmakuType[] values() {
        return (PrivilegeDanmakuType[]) $VALUES.clone();
    }

    static {
        PrivilegeDanmakuType privilegeDanmakuType = new PrivilegeDanmakuType("MultiLine", 0);
        MultiLine = privilegeDanmakuType;
        PrivilegeDanmakuType privilegeDanmakuType2 = new PrivilegeDanmakuType("SingleLine", 1);
        SingleLine = privilegeDanmakuType2;
        PrivilegeDanmakuType[] privilegeDanmakuTypeArr = {privilegeDanmakuType, privilegeDanmakuType2};
        $VALUES = privilegeDanmakuTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(privilegeDanmakuTypeArr);
    }

    public static PrivilegeDanmakuType valueOf(String str) {
        return (PrivilegeDanmakuType) Enum.valueOf(PrivilegeDanmakuType.class, str);
    }

    public PrivilegeDanmakuType(String str, int i) {
    }
}
