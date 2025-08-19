package com.bytedance.android.ec.opt.session.model;

import X.C592130N4e;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class StageType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StageType[] $VALUES;
    public static final C592130N4e Companion;
    public static final StageType NORMAL;
    public static final StageType VIRTUAL;

    public static EnumEntries<StageType> getEntries() {
        return $ENTRIES;
    }

    public static StageType[] values() {
        return (StageType[]) $VALUES.clone();
    }

    static {
        StageType stageType = new StageType("NORMAL", 0);
        NORMAL = stageType;
        StageType stageType2 = new StageType("VIRTUAL", 1);
        VIRTUAL = stageType2;
        StageType[] stageTypeArr = {stageType, stageType2};
        $VALUES = stageTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(stageTypeArr);
        Companion = new C592130N4e();
    }

    public static StageType valueOf(String str) {
        return (StageType) Enum.valueOf(StageType.class, str);
    }

    public StageType(String str, int i) {
    }
}
