package com.aweme.storage.autoclean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class AutoCleanOperateMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AutoCleanOperateMode[] $VALUES;
    public static final AutoCleanOperateMode DELETE;
    public static final AutoCleanOperateMode RECOVER;
    public static final AutoCleanOperateMode RENAME;
    public static final AutoCleanOperateMode RENAME_DELETE;
    public final int value;

    public static EnumEntries<AutoCleanOperateMode> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AutoCleanOperateMode[] values() {
        return (AutoCleanOperateMode[]) $VALUES.clone();
    }

    static {
        AutoCleanOperateMode autoCleanOperateMode = new AutoCleanOperateMode("DELETE", 0, 0);
        DELETE = autoCleanOperateMode;
        AutoCleanOperateMode autoCleanOperateMode2 = new AutoCleanOperateMode("RENAME_DELETE", 1, 1);
        RENAME_DELETE = autoCleanOperateMode2;
        AutoCleanOperateMode autoCleanOperateMode3 = new AutoCleanOperateMode("RENAME", 2, 2);
        RENAME = autoCleanOperateMode3;
        AutoCleanOperateMode autoCleanOperateMode4 = new AutoCleanOperateMode("RECOVER", 3, 3);
        RECOVER = autoCleanOperateMode4;
        AutoCleanOperateMode[] autoCleanOperateModeArr = {autoCleanOperateMode, autoCleanOperateMode2, autoCleanOperateMode3, autoCleanOperateMode4};
        $VALUES = autoCleanOperateModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(autoCleanOperateModeArr);
    }

    public static AutoCleanOperateMode valueOf(String str) {
        return (AutoCleanOperateMode) Enum.valueOf(AutoCleanOperateMode.class, str);
    }

    public AutoCleanOperateMode(String str, int i, int i2) {
        this.value = i2;
    }
}
