package com.bytedance.android.ec.model.response;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class LynxCellDataType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LynxCellDataType[] $VALUES;
    public static final LynxCellDataType TYPE_AI;
    public static final LynxCellDataType TYPE_INVALID;
    public static final LynxCellDataType TYPE_NPS;
    public final int type;

    public static EnumEntries<LynxCellDataType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static LynxCellDataType[] values() {
        return (LynxCellDataType[]) $VALUES.clone();
    }

    static {
        LynxCellDataType lynxCellDataType = new LynxCellDataType("TYPE_INVALID", 0, 0);
        TYPE_INVALID = lynxCellDataType;
        LynxCellDataType lynxCellDataType2 = new LynxCellDataType("TYPE_AI", 1, 1);
        TYPE_AI = lynxCellDataType2;
        LynxCellDataType lynxCellDataType3 = new LynxCellDataType("TYPE_NPS", 2, 2);
        TYPE_NPS = lynxCellDataType3;
        LynxCellDataType[] lynxCellDataTypeArr = {lynxCellDataType, lynxCellDataType2, lynxCellDataType3};
        $VALUES = lynxCellDataTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lynxCellDataTypeArr);
    }

    public static LynxCellDataType valueOf(String str) {
        return (LynxCellDataType) Enum.valueOf(LynxCellDataType.class, str);
    }

    public LynxCellDataType(String str, int i, int i2) {
        this.type = i2;
    }
}
