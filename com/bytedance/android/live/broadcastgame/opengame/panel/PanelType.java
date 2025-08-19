package com.bytedance.android.live.broadcastgame.opengame.panel;

import X.C1474860oNF;
import X.C1621630sBy;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class PanelType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PanelType[] $VALUES;
    public static final C1474860oNF Companion;
    public static final PanelType PANEL_TYPE_LANDSCAPE;
    public static final PanelType PANEL_TYPE_PORTRAIT;
    public static final PanelType PANEL_TYPE_X_SCREEN;
    public static final PanelType PANEL_TYPE_X_SCREEN_LOW;
    public int height;
    public final String type;
    public int width;

    public static EnumEntries<PanelType> getEntries() {
        return $ENTRIES;
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getType() {
        return this.type;
    }

    public final int getWidth() {
        return this.width;
    }

    public static PanelType[] values() {
        return (PanelType[]) $VALUES.clone();
    }

    static {
        PanelType panelType = new PanelType(0, C1621630sBy.LJJI(), (int) ((C1621630sBy.LJJI() * 0.736d) + C1621630sBy.LIZJ(68.0f)), "PANEL_TYPE_X_SCREEN_LOW", "xscreen_low");
        PANEL_TYPE_X_SCREEN_LOW = panelType;
        PanelType panelType2 = new PanelType(1, C1621630sBy.LJJI(), C1621630sBy.LJIL(), "PANEL_TYPE_PORTRAIT", "portrait");
        PANEL_TYPE_PORTRAIT = panelType2;
        PanelType panelType3 = new PanelType(2, C1621630sBy.LJJI(), C1621630sBy.LIZJ(484.0f), "PANEL_TYPE_X_SCREEN", "xscreen");
        PANEL_TYPE_X_SCREEN = panelType3;
        PanelType panelType4 = new PanelType(3, C1621630sBy.LJIL(), C1621630sBy.LJJI(), "PANEL_TYPE_LANDSCAPE", "landscape");
        PANEL_TYPE_LANDSCAPE = panelType4;
        PanelType[] panelTypeArr = {panelType, panelType2, panelType3, panelType4};
        $VALUES = panelTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(panelTypeArr);
        Companion = new C1474860oNF();
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public static PanelType valueOf(String str) {
        return (PanelType) Enum.valueOf(PanelType.class, str);
    }

    public final void updateWH(int i, int i2) {
        this.width = i;
        this.height = i2;
    }

    public PanelType(int i, int i2, int i3, String str, String str2) {
        this.type = str2;
        this.width = i2;
        this.height = i3;
    }
}
