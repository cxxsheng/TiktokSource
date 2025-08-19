package com.bytedance.android.live.revlink.impl.pk.feedview.frame;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class ModeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ModeType[] $VALUES;
    public static final ModeType BreakThough;
    public static final ModeType PK;
    public static final ModeType Vote;

    public static EnumEntries<ModeType> getEntries() {
        return $ENTRIES;
    }

    public static ModeType[] values() {
        return (ModeType[]) $VALUES.clone();
    }

    static {
        ModeType modeType = new ModeType("PK", 0);
        PK = modeType;
        ModeType modeType2 = new ModeType("Vote", 1);
        Vote = modeType2;
        ModeType modeType3 = new ModeType("BreakThough", 2);
        BreakThough = modeType3;
        ModeType[] modeTypeArr = {modeType, modeType2, modeType3};
        $VALUES = modeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(modeTypeArr);
    }

    public static ModeType valueOf(String str) {
        return (ModeType) Enum.valueOf(ModeType.class, str);
    }

    public ModeType(String str, int i) {
    }
}
