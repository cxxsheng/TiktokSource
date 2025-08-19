package com.bytedance.android.format.live.rips.interaction.cleanscreen.input;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PanelType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PanelType[] $VALUES;
    public static final PanelType SoftKeyBoard;
    public static final PanelType VOICE;
    public final int type;
    public final String typeName;

    public static EnumEntries<PanelType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public final String getTypeName() {
        return this.typeName;
    }

    public static PanelType[] values() {
        return (PanelType[]) $VALUES.clone();
    }

    static {
        PanelType panelType = new PanelType("SoftKeyBoard", 0, 0, "text");
        SoftKeyBoard = panelType;
        PanelType panelType2 = new PanelType("VOICE", 1, 1, "voice");
        VOICE = panelType2;
        PanelType[] panelTypeArr = {panelType, panelType2};
        $VALUES = panelTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(panelTypeArr);
    }

    public static PanelType valueOf(String str) {
        return (PanelType) Enum.valueOf(PanelType.class, str);
    }

    public PanelType(String str, int i, int i2, String str2) {
        this.type = i2;
        this.typeName = str2;
    }
}
