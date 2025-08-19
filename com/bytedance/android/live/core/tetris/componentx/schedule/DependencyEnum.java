package com.bytedance.android.live.core.tetris.componentx.schedule;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class DependencyEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DependencyEnum[] $VALUES;
    public static final DependencyEnum AFTER;
    public static final DependencyEnum BEFORE;

    public static EnumEntries<DependencyEnum> getEntries() {
        return $ENTRIES;
    }

    public static DependencyEnum[] values() {
        return (DependencyEnum[]) $VALUES.clone();
    }

    static {
        DependencyEnum dependencyEnum = new DependencyEnum("BEFORE", 0);
        BEFORE = dependencyEnum;
        DependencyEnum dependencyEnum2 = new DependencyEnum("AFTER", 1);
        AFTER = dependencyEnum2;
        DependencyEnum[] dependencyEnumArr = {dependencyEnum, dependencyEnum2};
        $VALUES = dependencyEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dependencyEnumArr);
    }

    public static DependencyEnum valueOf(String str) {
        return (DependencyEnum) Enum.valueOf(DependencyEnum.class, str);
    }

    public DependencyEnum(String str, int i) {
    }
}
