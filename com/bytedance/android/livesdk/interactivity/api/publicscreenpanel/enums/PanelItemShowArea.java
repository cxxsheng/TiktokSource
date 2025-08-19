package com.bytedance.android.livesdk.interactivity.api.publicscreenpanel.enums;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class PanelItemShowArea {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PanelItemShowArea[] $VALUES;
    public static final PanelItemShowArea BOTTOM;
    public static final PanelItemShowArea MIDDLE;
    public static final PanelItemShowArea TOP;

    public static EnumEntries<PanelItemShowArea> getEntries() {
        return $ENTRIES;
    }

    public static PanelItemShowArea[] values() {
        return (PanelItemShowArea[]) $VALUES.clone();
    }

    static {
        PanelItemShowArea panelItemShowArea = new PanelItemShowArea("TOP", 0);
        TOP = panelItemShowArea;
        PanelItemShowArea panelItemShowArea2 = new PanelItemShowArea("MIDDLE", 1);
        MIDDLE = panelItemShowArea2;
        PanelItemShowArea panelItemShowArea3 = new PanelItemShowArea("BOTTOM", 2);
        BOTTOM = panelItemShowArea3;
        PanelItemShowArea[] panelItemShowAreaArr = {panelItemShowArea, panelItemShowArea2, panelItemShowArea3};
        $VALUES = panelItemShowAreaArr;
        $ENTRIES = EnumEntriesKt.enumEntries(panelItemShowAreaArr);
    }

    public static PanelItemShowArea valueOf(String str) {
        return (PanelItemShowArea) Enum.valueOf(PanelItemShowArea.class, str);
    }

    public PanelItemShowArea(String str, int i) {
    }
}
