package com.bytedance.android.live.revlink.impl.multianchor.dynamic;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class FormatType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FormatType[] $VALUES;
    public static final FormatType NEW;
    public static final FormatType OLD;

    public static EnumEntries<FormatType> getEntries() {
        return $ENTRIES;
    }

    public static FormatType[] values() {
        return (FormatType[]) $VALUES.clone();
    }

    static {
        FormatType formatType = new FormatType("OLD", 0);
        OLD = formatType;
        FormatType formatType2 = new FormatType("NEW", 1);
        NEW = formatType2;
        FormatType[] formatTypeArr = {formatType, formatType2};
        $VALUES = formatTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(formatTypeArr);
    }

    public static FormatType valueOf(String str) {
        return (FormatType) Enum.valueOf(FormatType.class, str);
    }

    public FormatType(String str, int i) {
    }
}
