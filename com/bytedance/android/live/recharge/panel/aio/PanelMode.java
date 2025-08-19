package com.bytedance.android.live.recharge.panel.aio;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PanelMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PanelMode[] $VALUES;
    public static final PanelMode NORMAL_MODE;
    public static final PanelMode NO_PASSWD_MODE;
    public static final PanelMode UNKNOWN_MODE;
    public final int mode;

    public static EnumEntries<PanelMode> getEntries() {
        return $ENTRIES;
    }

    public final int getMode() {
        return this.mode;
    }

    public static PanelMode[] values() {
        return (PanelMode[]) $VALUES.clone();
    }

    static {
        PanelMode panelMode = new PanelMode("UNKNOWN_MODE", 0, 0);
        UNKNOWN_MODE = panelMode;
        PanelMode panelMode2 = new PanelMode("NORMAL_MODE", 1, 1);
        NORMAL_MODE = panelMode2;
        PanelMode panelMode3 = new PanelMode("NO_PASSWD_MODE", 2, 2);
        NO_PASSWD_MODE = panelMode3;
        PanelMode[] panelModeArr = {panelMode, panelMode2, panelMode3};
        $VALUES = panelModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(panelModeArr);
    }

    public static PanelMode valueOf(String str) {
        return (PanelMode) Enum.valueOf(PanelMode.class, str);
    }

    public PanelMode(String str, int i, int i2) {
        this.mode = i2;
    }
}
