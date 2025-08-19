package com.bytedance.android.livesdk.gift.platform.core.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SeriesSendType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SeriesSendType[] $VALUES;
    public static final SeriesSendType ALL;
    public static final SeriesSendType NONE;
    public static final SeriesSendType SINGLE;

    public static EnumEntries<SeriesSendType> getEntries() {
        return $ENTRIES;
    }

    public static SeriesSendType[] values() {
        return (SeriesSendType[]) $VALUES.clone();
    }

    static {
        SeriesSendType seriesSendType = new SeriesSendType("NONE", 0);
        NONE = seriesSendType;
        SeriesSendType seriesSendType2 = new SeriesSendType("ALL", 1);
        ALL = seriesSendType2;
        SeriesSendType seriesSendType3 = new SeriesSendType("SINGLE", 2);
        SINGLE = seriesSendType3;
        SeriesSendType[] seriesSendTypeArr = {seriesSendType, seriesSendType2, seriesSendType3};
        $VALUES = seriesSendTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(seriesSendTypeArr);
    }

    public static SeriesSendType valueOf(String str) {
        return (SeriesSendType) Enum.valueOf(SeriesSendType.class, str);
    }

    public SeriesSendType(String str, int i) {
    }
}
