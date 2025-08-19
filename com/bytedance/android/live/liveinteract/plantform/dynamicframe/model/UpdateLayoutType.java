package com.bytedance.android.live.liveinteract.plantform.dynamicframe.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class UpdateLayoutType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UpdateLayoutType[] $VALUES;
    public static final UpdateLayoutType RESET;
    public static final UpdateLayoutType UPDATE;

    public static EnumEntries<UpdateLayoutType> getEntries() {
        return $ENTRIES;
    }

    public static UpdateLayoutType[] values() {
        return (UpdateLayoutType[]) $VALUES.clone();
    }

    static {
        UpdateLayoutType updateLayoutType = new UpdateLayoutType("UPDATE", 0);
        UPDATE = updateLayoutType;
        UpdateLayoutType updateLayoutType2 = new UpdateLayoutType("RESET", 1);
        RESET = updateLayoutType2;
        UpdateLayoutType[] updateLayoutTypeArr = {updateLayoutType, updateLayoutType2};
        $VALUES = updateLayoutTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(updateLayoutTypeArr);
    }

    public static UpdateLayoutType valueOf(String str) {
        return (UpdateLayoutType) Enum.valueOf(UpdateLayoutType.class, str);
    }

    public UpdateLayoutType(String str, int i) {
    }
}
