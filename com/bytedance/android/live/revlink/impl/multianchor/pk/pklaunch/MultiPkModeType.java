package com.bytedance.android.live.revlink.impl.multianchor.pk.pklaunch;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class MultiPkModeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MultiPkModeType[] $VALUES;
    public static final MultiPkModeType BOTH;
    public static final MultiPkModeType PERSONAL;
    public static final MultiPkModeType TEAM;

    public static EnumEntries<MultiPkModeType> getEntries() {
        return $ENTRIES;
    }

    public static MultiPkModeType[] values() {
        return (MultiPkModeType[]) $VALUES.clone();
    }

    static {
        MultiPkModeType multiPkModeType = new MultiPkModeType("BOTH", 0);
        BOTH = multiPkModeType;
        MultiPkModeType multiPkModeType2 = new MultiPkModeType("PERSONAL", 1);
        PERSONAL = multiPkModeType2;
        MultiPkModeType multiPkModeType3 = new MultiPkModeType("TEAM", 2);
        TEAM = multiPkModeType3;
        MultiPkModeType[] multiPkModeTypeArr = {multiPkModeType, multiPkModeType2, multiPkModeType3};
        $VALUES = multiPkModeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(multiPkModeTypeArr);
    }

    public static MultiPkModeType valueOf(String str) {
        return (MultiPkModeType) Enum.valueOf(MultiPkModeType.class, str);
    }

    public MultiPkModeType(String str, int i) {
    }
}
