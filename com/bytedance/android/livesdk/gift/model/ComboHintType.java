package com.bytedance.android.livesdk.gift.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ComboHintType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ComboHintType[] $VALUES;
    public static final ComboHintType COMMON;
    public static final ComboHintType FIRST_TIME;
    public final int type;

    public static EnumEntries<ComboHintType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static ComboHintType[] values() {
        return (ComboHintType[]) $VALUES.clone();
    }

    static {
        ComboHintType comboHintType = new ComboHintType("FIRST_TIME", 0, 1);
        FIRST_TIME = comboHintType;
        ComboHintType comboHintType2 = new ComboHintType("COMMON", 1, 2);
        COMMON = comboHintType2;
        ComboHintType[] comboHintTypeArr = {comboHintType, comboHintType2};
        $VALUES = comboHintTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(comboHintTypeArr);
    }

    public static ComboHintType valueOf(String str) {
        return (ComboHintType) Enum.valueOf(ComboHintType.class, str);
    }

    public ComboHintType(String str, int i, int i2) {
        this.type = i2;
    }
}
