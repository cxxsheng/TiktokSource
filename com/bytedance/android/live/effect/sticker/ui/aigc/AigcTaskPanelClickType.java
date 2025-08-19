package com.bytedance.android.live.effect.sticker.ui.aigc;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class AigcTaskPanelClickType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AigcTaskPanelClickType[] $VALUES;
    public static final AigcTaskPanelClickType Generate;
    public static final AigcTaskPanelClickType ReGenerate;
    public static final AigcTaskPanelClickType ReSelectKeyword;
    public final String typeName;

    public static EnumEntries<AigcTaskPanelClickType> getEntries() {
        return $ENTRIES;
    }

    public final String getTypeName() {
        return this.typeName;
    }

    public static AigcTaskPanelClickType[] values() {
        return (AigcTaskPanelClickType[]) $VALUES.clone();
    }

    static {
        AigcTaskPanelClickType aigcTaskPanelClickType = new AigcTaskPanelClickType("Generate", 0, "generate");
        Generate = aigcTaskPanelClickType;
        AigcTaskPanelClickType aigcTaskPanelClickType2 = new AigcTaskPanelClickType("ReGenerate", 1, "regenerate");
        ReGenerate = aigcTaskPanelClickType2;
        AigcTaskPanelClickType aigcTaskPanelClickType3 = new AigcTaskPanelClickType("ReSelectKeyword", 2, "select_keyword");
        ReSelectKeyword = aigcTaskPanelClickType3;
        AigcTaskPanelClickType[] aigcTaskPanelClickTypeArr = {aigcTaskPanelClickType, aigcTaskPanelClickType2, aigcTaskPanelClickType3};
        $VALUES = aigcTaskPanelClickTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aigcTaskPanelClickTypeArr);
    }

    public static AigcTaskPanelClickType valueOf(String str) {
        return (AigcTaskPanelClickType) Enum.valueOf(AigcTaskPanelClickType.class, str);
    }

    public AigcTaskPanelClickType(String str, int i, String str2) {
        this.typeName = str2;
    }
}
