package com.bytedance.android.live.ktv.common.tuningpanel.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class TuningButtonType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TuningButtonType[] $VALUES;
    public static final TuningButtonType ECHO_ITEM;
    public static final TuningButtonType ORIGIN_ITEM;
    public static final TuningButtonType SCORE_ITEM;
    public final int value;

    public static EnumEntries<TuningButtonType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static TuningButtonType[] values() {
        return (TuningButtonType[]) $VALUES.clone();
    }

    static {
        TuningButtonType tuningButtonType = new TuningButtonType("ORIGIN_ITEM", 0, 0);
        ORIGIN_ITEM = tuningButtonType;
        TuningButtonType tuningButtonType2 = new TuningButtonType("SCORE_ITEM", 1, 1);
        SCORE_ITEM = tuningButtonType2;
        TuningButtonType tuningButtonType3 = new TuningButtonType("ECHO_ITEM", 2, 2);
        ECHO_ITEM = tuningButtonType3;
        TuningButtonType[] tuningButtonTypeArr = {tuningButtonType, tuningButtonType2, tuningButtonType3};
        $VALUES = tuningButtonTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tuningButtonTypeArr);
    }

    public static TuningButtonType valueOf(String str) {
        return (TuningButtonType) Enum.valueOf(TuningButtonType.class, str);
    }

    public TuningButtonType(String str, int i, int i2) {
        this.value = i2;
    }
}
