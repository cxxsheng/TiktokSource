package com.bytedance.android.format.model;

import X.C928480a9z;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class FormatLivePlayType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FormatLivePlayType[] $VALUES;
    public static final C928480a9z Companion;
    public static final FormatLivePlayType UNKNOWN;
    public static final FormatLivePlayType V1;
    public static final FormatLivePlayType V2;
    public static final FormatLivePlayType V3;
    public static final FormatLivePlayType V4;
    public final int type;

    public static EnumEntries<FormatLivePlayType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static FormatLivePlayType[] values() {
        return (FormatLivePlayType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0a9z] */
    static {
        FormatLivePlayType formatLivePlayType = new FormatLivePlayType("UNKNOWN", 0, 0);
        UNKNOWN = formatLivePlayType;
        FormatLivePlayType formatLivePlayType2 = new FormatLivePlayType("V1", 1, 1);
        V1 = formatLivePlayType2;
        FormatLivePlayType formatLivePlayType3 = new FormatLivePlayType("V2", 2, 2);
        V2 = formatLivePlayType3;
        FormatLivePlayType formatLivePlayType4 = new FormatLivePlayType("V3", 3, 3);
        V3 = formatLivePlayType4;
        FormatLivePlayType formatLivePlayType5 = new FormatLivePlayType("V4", 4, 4);
        V4 = formatLivePlayType5;
        FormatLivePlayType[] formatLivePlayTypeArr = {formatLivePlayType, formatLivePlayType2, formatLivePlayType3, formatLivePlayType4, formatLivePlayType5};
        $VALUES = formatLivePlayTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(formatLivePlayTypeArr);
        Companion = new Object() { // from class: X.0a9z
        };
    }

    public static FormatLivePlayType valueOf(String str) {
        return (FormatLivePlayType) Enum.valueOf(FormatLivePlayType.class, str);
    }

    public FormatLivePlayType(String str, int i, int i2) {
        this.type = i2;
    }
}
