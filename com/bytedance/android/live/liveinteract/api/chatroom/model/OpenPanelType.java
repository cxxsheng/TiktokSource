package com.bytedance.android.live.liveinteract.api.chatroom.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class OpenPanelType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OpenPanelType[] $VALUES;
    public static final OpenPanelType LINK_METHOD_SETTING_PANEL;
    public static final OpenPanelType NONE;
    public static final OpenPanelType PAID_LINK_SETTING_PANEL;
    public final int value;

    public static EnumEntries<OpenPanelType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static OpenPanelType[] values() {
        return (OpenPanelType[]) $VALUES.clone();
    }

    static {
        OpenPanelType openPanelType = new OpenPanelType("NONE", 0, 0);
        NONE = openPanelType;
        OpenPanelType openPanelType2 = new OpenPanelType("LINK_METHOD_SETTING_PANEL", 1, 1);
        LINK_METHOD_SETTING_PANEL = openPanelType2;
        OpenPanelType openPanelType3 = new OpenPanelType("PAID_LINK_SETTING_PANEL", 2, 2);
        PAID_LINK_SETTING_PANEL = openPanelType3;
        OpenPanelType[] openPanelTypeArr = {openPanelType, openPanelType2, openPanelType3};
        $VALUES = openPanelTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(openPanelTypeArr);
    }

    public static OpenPanelType valueOf(String str) {
        return (OpenPanelType) Enum.valueOf(OpenPanelType.class, str);
    }

    public OpenPanelType(String str, int i, int i2) {
        this.value = i2;
    }
}
