package com.bytedance.android.live.liveinteract.plantform.dynamicframe.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class StageUpdateType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StageUpdateType[] $VALUES;
    public static final StageUpdateType INSERT;
    public static final StageUpdateType REMOVE;
    public static final StageUpdateType UPDATE;

    public static EnumEntries<StageUpdateType> getEntries() {
        return $ENTRIES;
    }

    public static StageUpdateType[] values() {
        return (StageUpdateType[]) $VALUES.clone();
    }

    static {
        StageUpdateType stageUpdateType = new StageUpdateType("INSERT", 0);
        INSERT = stageUpdateType;
        StageUpdateType stageUpdateType2 = new StageUpdateType("REMOVE", 1);
        REMOVE = stageUpdateType2;
        StageUpdateType stageUpdateType3 = new StageUpdateType("UPDATE", 2);
        UPDATE = stageUpdateType3;
        StageUpdateType[] stageUpdateTypeArr = {stageUpdateType, stageUpdateType2, stageUpdateType3};
        $VALUES = stageUpdateTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(stageUpdateTypeArr);
    }

    public static StageUpdateType valueOf(String str) {
        return (StageUpdateType) Enum.valueOf(StageUpdateType.class, str);
    }

    public StageUpdateType(String str, int i) {
    }
}
