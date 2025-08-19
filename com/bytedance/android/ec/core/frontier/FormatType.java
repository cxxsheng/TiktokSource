package com.bytedance.android.ec.core.frontier;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class FormatType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FormatType[] $VALUES;
    public static final FormatType JSON;
    public static final FormatType PROTOBUF;
    public static final FormatType THRIFT;
    public final String type;

    public static EnumEntries<FormatType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static FormatType[] values() {
        return (FormatType[]) $VALUES.clone();
    }

    static {
        FormatType formatType = new FormatType("JSON", 0, "application/json");
        JSON = formatType;
        FormatType formatType2 = new FormatType("PROTOBUF", 1, "application/vnd.google.protobuf");
        PROTOBUF = formatType2;
        FormatType formatType3 = new FormatType("THRIFT", 2, "thrift");
        THRIFT = formatType3;
        FormatType[] formatTypeArr = {formatType, formatType2, formatType3};
        $VALUES = formatTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(formatTypeArr);
    }

    public static FormatType valueOf(String str) {
        return (FormatType) Enum.valueOf(FormatType.class, str);
    }

    public FormatType(String str, int i, String str2) {
        this.type = str2;
    }
}
