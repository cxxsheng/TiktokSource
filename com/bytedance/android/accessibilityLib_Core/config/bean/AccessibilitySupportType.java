package com.bytedance.android.accessibilityLib_Core.config.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class AccessibilitySupportType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AccessibilitySupportType[] $VALUES;
    public static final AccessibilitySupportType CustomView;
    public static final AccessibilitySupportType Merge;
    public static final AccessibilitySupportType SetLabel;

    public static EnumEntries<AccessibilitySupportType> getEntries() {
        return $ENTRIES;
    }

    public static AccessibilitySupportType[] values() {
        return (AccessibilitySupportType[]) $VALUES.clone();
    }

    static {
        AccessibilitySupportType accessibilitySupportType = new AccessibilitySupportType("SetLabel", 0);
        SetLabel = accessibilitySupportType;
        AccessibilitySupportType accessibilitySupportType2 = new AccessibilitySupportType("Merge", 1);
        Merge = accessibilitySupportType2;
        AccessibilitySupportType accessibilitySupportType3 = new AccessibilitySupportType("CustomView", 2);
        CustomView = accessibilitySupportType3;
        AccessibilitySupportType[] accessibilitySupportTypeArr = {accessibilitySupportType, accessibilitySupportType2, accessibilitySupportType3};
        $VALUES = accessibilitySupportTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(accessibilitySupportTypeArr);
    }

    public static AccessibilitySupportType valueOf(String str) {
        return (AccessibilitySupportType) Enum.valueOf(AccessibilitySupportType.class, str);
    }

    public AccessibilitySupportType(String str, int i) {
    }
}
