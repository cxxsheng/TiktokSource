package com.bytedance.android.live.liveinteract.plantform.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class OpenPanelSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OpenPanelSource[] $VALUES;
    public static final OpenPanelSource APPLY_PANEL;
    public static final OpenPanelSource INTERACTION_BUTTON;
    public static final OpenPanelSource LINK_INTERACT_PANEL_TAB;
    public static final OpenPanelSource LINK_PLAYMODE_PANEL;
    public static final OpenPanelSource LINK_SETTING_PANEL;
    public static final OpenPanelSource PK_ICON;
    public static final OpenPanelSource USE_RECENTLY;
    public final String value;

    public static EnumEntries<OpenPanelSource> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static OpenPanelSource[] values() {
        return (OpenPanelSource[]) $VALUES.clone();
    }

    static {
        OpenPanelSource openPanelSource = new OpenPanelSource("LINK_SETTING_PANEL", 0, "link_setting_panel");
        LINK_SETTING_PANEL = openPanelSource;
        OpenPanelSource openPanelSource2 = new OpenPanelSource("LINK_INTERACT_PANEL_TAB", 1, "link_interact_panel_tab");
        LINK_INTERACT_PANEL_TAB = openPanelSource2;
        OpenPanelSource openPanelSource3 = new OpenPanelSource("USE_RECENTLY", 2, "use_recently");
        USE_RECENTLY = openPanelSource3;
        OpenPanelSource openPanelSource4 = new OpenPanelSource("INTERACTION_BUTTON", 3, "interaction_button");
        INTERACTION_BUTTON = openPanelSource4;
        OpenPanelSource openPanelSource5 = new OpenPanelSource("APPLY_PANEL", 4, "apply_panel");
        APPLY_PANEL = openPanelSource5;
        OpenPanelSource openPanelSource6 = new OpenPanelSource("LINK_PLAYMODE_PANEL", 5, "link_playmode_panel");
        LINK_PLAYMODE_PANEL = openPanelSource6;
        OpenPanelSource openPanelSource7 = new OpenPanelSource("PK_ICON", 6, "pk_icon");
        PK_ICON = openPanelSource7;
        OpenPanelSource[] openPanelSourceArr = {openPanelSource, openPanelSource2, openPanelSource3, openPanelSource4, openPanelSource5, openPanelSource6, openPanelSource7};
        $VALUES = openPanelSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(openPanelSourceArr);
    }

    public static OpenPanelSource valueOf(String str) {
        return (OpenPanelSource) Enum.valueOf(OpenPanelSource.class, str);
    }

    public OpenPanelSource(String str, int i, String str2) {
        this.value = str2;
    }
}
