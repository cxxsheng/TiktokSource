package com.bytedance.android.livesdk.ktvapi.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes51.dex */
public final class PanelType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PanelType[] $VALUES;
    public static final PanelType ORDER_SONG_PANEL;
    public static final PanelType UNKNOWN;
    public final String value;

    public static EnumEntries<PanelType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static PanelType[] values() {
        return (PanelType[]) $VALUES.clone();
    }

    static {
        PanelType panelType = new PanelType("UNKNOWN", 0, "unknown");
        UNKNOWN = panelType;
        PanelType panelType2 = new PanelType("ORDER_SONG_PANEL", 1, "order_song_panel");
        ORDER_SONG_PANEL = panelType2;
        PanelType[] panelTypeArr = {panelType, panelType2};
        $VALUES = panelTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(panelTypeArr);
    }

    public static PanelType valueOf(String str) {
        return (PanelType) Enum.valueOf(PanelType.class, str);
    }

    public PanelType(String str, int i, String str2) {
        this.value = str2;
    }
}
