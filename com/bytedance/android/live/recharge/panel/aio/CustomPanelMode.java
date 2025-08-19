package com.bytedance.android.live.recharge.panel.aio;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class CustomPanelMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CustomPanelMode[] $VALUES;
    public static final CustomPanelMode INPUT;
    public static final CustomPanelMode RECHARGE;
    public static final CustomPanelMode UNKNOWN;
    public final int mode;

    public static EnumEntries<CustomPanelMode> getEntries() {
        return $ENTRIES;
    }

    public final int getMode() {
        return this.mode;
    }

    public static CustomPanelMode[] values() {
        return (CustomPanelMode[]) $VALUES.clone();
    }

    static {
        CustomPanelMode customPanelMode = new CustomPanelMode("UNKNOWN", 0, 0);
        UNKNOWN = customPanelMode;
        CustomPanelMode customPanelMode2 = new CustomPanelMode("RECHARGE", 1, 1);
        RECHARGE = customPanelMode2;
        CustomPanelMode customPanelMode3 = new CustomPanelMode("INPUT", 2, 2);
        INPUT = customPanelMode3;
        CustomPanelMode[] customPanelModeArr = {customPanelMode, customPanelMode2, customPanelMode3};
        $VALUES = customPanelModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(customPanelModeArr);
    }

    public static CustomPanelMode valueOf(String str) {
        return (CustomPanelMode) Enum.valueOf(CustomPanelMode.class, str);
    }

    public CustomPanelMode(String str, int i, int i2) {
        this.mode = i2;
    }
}
