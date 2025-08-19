package com.bytedance.android.live.revlink.impl.behavior;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class IvPkId {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IvPkId[] $VALUES;
    public static final IvPkId BAK;
    public static final IvPkId MAIN;

    public static EnumEntries<IvPkId> getEntries() {
        return $ENTRIES;
    }

    public static IvPkId[] values() {
        return (IvPkId[]) $VALUES.clone();
    }

    static {
        IvPkId ivPkId = new IvPkId("MAIN", 0);
        MAIN = ivPkId;
        IvPkId ivPkId2 = new IvPkId("BAK", 1);
        BAK = ivPkId2;
        IvPkId[] ivPkIdArr = {ivPkId, ivPkId2};
        $VALUES = ivPkIdArr;
        $ENTRIES = EnumEntriesKt.enumEntries(ivPkIdArr);
    }

    public static IvPkId valueOf(String str) {
        return (IvPkId) Enum.valueOf(IvPkId.class, str);
    }

    public IvPkId(String str, int i) {
    }
}
