package com.bytedance.android.live.revlink.impl.control.launchcontext;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PkAnchorLaunchType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PkAnchorLaunchType[] $VALUES;
    public static final PkAnchorLaunchType RECEIVE_REPLY;
    public static final PkAnchorLaunchType REPLY_SUCCESS;
    public static final PkAnchorLaunchType REPLY_SUCCESS_ADVANCE;
    public static final PkAnchorLaunchType SWITCH_FROM_LINK;

    public static EnumEntries<PkAnchorLaunchType> getEntries() {
        return $ENTRIES;
    }

    public static PkAnchorLaunchType[] values() {
        return (PkAnchorLaunchType[]) $VALUES.clone();
    }

    static {
        PkAnchorLaunchType pkAnchorLaunchType = new PkAnchorLaunchType("RECEIVE_REPLY", 0);
        RECEIVE_REPLY = pkAnchorLaunchType;
        PkAnchorLaunchType pkAnchorLaunchType2 = new PkAnchorLaunchType("REPLY_SUCCESS", 1);
        REPLY_SUCCESS = pkAnchorLaunchType2;
        PkAnchorLaunchType pkAnchorLaunchType3 = new PkAnchorLaunchType("REPLY_SUCCESS_ADVANCE", 2);
        REPLY_SUCCESS_ADVANCE = pkAnchorLaunchType3;
        PkAnchorLaunchType pkAnchorLaunchType4 = new PkAnchorLaunchType("SWITCH_FROM_LINK", 3);
        SWITCH_FROM_LINK = pkAnchorLaunchType4;
        PkAnchorLaunchType[] pkAnchorLaunchTypeArr = {pkAnchorLaunchType, pkAnchorLaunchType2, pkAnchorLaunchType3, pkAnchorLaunchType4};
        $VALUES = pkAnchorLaunchTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pkAnchorLaunchTypeArr);
    }

    public static PkAnchorLaunchType valueOf(String str) {
        return (PkAnchorLaunchType) Enum.valueOf(PkAnchorLaunchType.class, str);
    }

    public PkAnchorLaunchType(String str, int i) {
    }
}
