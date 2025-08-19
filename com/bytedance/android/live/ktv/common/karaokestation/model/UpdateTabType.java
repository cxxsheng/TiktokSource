package com.bytedance.android.live.ktv.common.karaokestation.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes51.dex */
public final class UpdateTabType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UpdateTabType[] $VALUES;
    public static final UpdateTabType DEFAULT;
    public static final UpdateTabType DIRECT_CLICK;
    public static final UpdateTabType INDIRECT_CLICK;
    public final int value;

    public static EnumEntries<UpdateTabType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static UpdateTabType[] values() {
        return (UpdateTabType[]) $VALUES.clone();
    }

    static {
        UpdateTabType updateTabType = new UpdateTabType("DEFAULT", 0, 0);
        DEFAULT = updateTabType;
        UpdateTabType updateTabType2 = new UpdateTabType("DIRECT_CLICK", 1, 1);
        DIRECT_CLICK = updateTabType2;
        UpdateTabType updateTabType3 = new UpdateTabType("INDIRECT_CLICK", 2, 2);
        INDIRECT_CLICK = updateTabType3;
        UpdateTabType[] updateTabTypeArr = {updateTabType, updateTabType2, updateTabType3};
        $VALUES = updateTabTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(updateTabTypeArr);
    }

    public static UpdateTabType valueOf(String str) {
        return (UpdateTabType) Enum.valueOf(UpdateTabType.class, str);
    }

    public UpdateTabType(String str, int i, int i2) {
        this.value = i2;
    }
}
