package com.aweme.storage.autoclean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class AutoCleanTargetType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AutoCleanTargetType[] $VALUES;
    public static final AutoCleanTargetType CHILD_DIR_FILE;
    public static final AutoCleanTargetType CHILD_FILE;
    public static final AutoCleanTargetType SELF;
    public final int value;

    public static EnumEntries<AutoCleanTargetType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AutoCleanTargetType[] values() {
        return (AutoCleanTargetType[]) $VALUES.clone();
    }

    static {
        AutoCleanTargetType autoCleanTargetType = new AutoCleanTargetType("CHILD_DIR_FILE", 0, 0);
        CHILD_DIR_FILE = autoCleanTargetType;
        AutoCleanTargetType autoCleanTargetType2 = new AutoCleanTargetType("SELF", 1, 1);
        SELF = autoCleanTargetType2;
        AutoCleanTargetType autoCleanTargetType3 = new AutoCleanTargetType("CHILD_FILE", 2, 2);
        CHILD_FILE = autoCleanTargetType3;
        AutoCleanTargetType[] autoCleanTargetTypeArr = {autoCleanTargetType, autoCleanTargetType2, autoCleanTargetType3};
        $VALUES = autoCleanTargetTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(autoCleanTargetTypeArr);
    }

    public static AutoCleanTargetType valueOf(String str) {
        return (AutoCleanTargetType) Enum.valueOf(AutoCleanTargetType.class, str);
    }

    public AutoCleanTargetType(String str, int i, int i2) {
        this.value = i2;
    }
}
