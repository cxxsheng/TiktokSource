package com.bytedance.android.live.broadcastgame.opengame.panel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class OpenPanelType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OpenPanelType[] $VALUES;
    public static final OpenPanelType FULL_SCREEN_OPEN_PANEL;
    public static final OpenPanelType OPEN_PANEL;

    public static EnumEntries<OpenPanelType> getEntries() {
        return $ENTRIES;
    }

    public static OpenPanelType[] values() {
        return (OpenPanelType[]) $VALUES.clone();
    }

    static {
        OpenPanelType openPanelType = new OpenPanelType("OPEN_PANEL", 0);
        OPEN_PANEL = openPanelType;
        OpenPanelType openPanelType2 = new OpenPanelType("FULL_SCREEN_OPEN_PANEL", 1);
        FULL_SCREEN_OPEN_PANEL = openPanelType2;
        OpenPanelType[] openPanelTypeArr = {openPanelType, openPanelType2};
        $VALUES = openPanelTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(openPanelTypeArr);
    }

    public static OpenPanelType valueOf(String str) {
        return (OpenPanelType) Enum.valueOf(OpenPanelType.class, str);
    }

    public OpenPanelType(String str, int i) {
    }
}
