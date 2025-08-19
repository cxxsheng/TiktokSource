package com.bytedance.android.gamecp.common.track.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class GPTrackDataType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GPTrackDataType[] $VALUES;
    public static final GPTrackDataType MODULE;
    public static final GPTrackDataType PAGE;
    public static final GPTrackDataType Result;
    public final String value;

    public static EnumEntries<GPTrackDataType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static GPTrackDataType[] values() {
        return (GPTrackDataType[]) $VALUES.clone();
    }

    public int getIntValue() {
        if (this == PAGE) {
            return 0;
        }
        if (this == MODULE) {
            return 1;
        }
        return 2;
    }

    static {
        GPTrackDataType gPTrackDataType = new GPTrackDataType("PAGE", 0, "page");
        PAGE = gPTrackDataType;
        GPTrackDataType gPTrackDataType2 = new GPTrackDataType("MODULE", 1, "module");
        MODULE = gPTrackDataType2;
        GPTrackDataType gPTrackDataType3 = new GPTrackDataType("Result", 2, "result");
        Result = gPTrackDataType3;
        GPTrackDataType[] gPTrackDataTypeArr = {gPTrackDataType, gPTrackDataType2, gPTrackDataType3};
        $VALUES = gPTrackDataTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(gPTrackDataTypeArr);
    }

    public static GPTrackDataType valueOf(String str) {
        return (GPTrackDataType) Enum.valueOf(GPTrackDataType.class, str);
    }

    public GPTrackDataType(String str, int i, String str2) {
        this.value = str2;
    }
}
