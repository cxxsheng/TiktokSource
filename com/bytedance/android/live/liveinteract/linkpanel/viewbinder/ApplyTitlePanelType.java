package com.bytedance.android.live.liveinteract.linkpanel.viewbinder;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class ApplyTitlePanelType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ApplyTitlePanelType[] $VALUES;
    public static final ApplyTitlePanelType ANCHOR_APPLY;
    public static final ApplyTitlePanelType GUEST_APPLY;
    public static final ApplyTitlePanelType UNKNOWN;

    public static EnumEntries<ApplyTitlePanelType> getEntries() {
        return $ENTRIES;
    }

    public static ApplyTitlePanelType[] values() {
        return (ApplyTitlePanelType[]) $VALUES.clone();
    }

    static {
        ApplyTitlePanelType applyTitlePanelType = new ApplyTitlePanelType("UNKNOWN", 0);
        UNKNOWN = applyTitlePanelType;
        ApplyTitlePanelType applyTitlePanelType2 = new ApplyTitlePanelType("GUEST_APPLY", 1);
        GUEST_APPLY = applyTitlePanelType2;
        ApplyTitlePanelType applyTitlePanelType3 = new ApplyTitlePanelType("ANCHOR_APPLY", 2);
        ANCHOR_APPLY = applyTitlePanelType3;
        ApplyTitlePanelType[] applyTitlePanelTypeArr = {applyTitlePanelType, applyTitlePanelType2, applyTitlePanelType3};
        $VALUES = applyTitlePanelTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(applyTitlePanelTypeArr);
    }

    public static ApplyTitlePanelType valueOf(String str) {
        return (ApplyTitlePanelType) Enum.valueOf(ApplyTitlePanelType.class, str);
    }

    public ApplyTitlePanelType(String str, int i) {
    }
}
