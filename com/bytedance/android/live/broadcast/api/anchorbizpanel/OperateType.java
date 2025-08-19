package com.bytedance.android.live.broadcast.api.anchorbizpanel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class OperateType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OperateType[] $VALUES;
    public static final OperateType ENTER;
    public static final OperateType EXIT;

    public static EnumEntries<OperateType> getEntries() {
        return $ENTRIES;
    }

    public static OperateType[] values() {
        return (OperateType[]) $VALUES.clone();
    }

    static {
        OperateType operateType = new OperateType("ENTER", 0);
        ENTER = operateType;
        OperateType operateType2 = new OperateType("EXIT", 1);
        EXIT = operateType2;
        OperateType[] operateTypeArr = {operateType, operateType2};
        $VALUES = operateTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(operateTypeArr);
    }

    public static OperateType valueOf(String str) {
        return (OperateType) Enum.valueOf(OperateType.class, str);
    }

    public OperateType(String str, int i) {
    }
}
