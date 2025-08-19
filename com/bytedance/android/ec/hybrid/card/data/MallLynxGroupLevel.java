package com.bytedance.android.ec.hybrid.card.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class MallLynxGroupLevel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MallLynxGroupLevel[] $VALUES;
    public static final MallLynxGroupLevel NONE;
    public static final MallLynxGroupLevel SHARE_DATA;
    public static final MallLynxGroupLevel SHARE_DATA_WHITEBOARD;
    public final String value;

    public static EnumEntries<MallLynxGroupLevel> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static MallLynxGroupLevel[] values() {
        return (MallLynxGroupLevel[]) $VALUES.clone();
    }

    static {
        MallLynxGroupLevel mallLynxGroupLevel = new MallLynxGroupLevel("NONE", 0, "none");
        NONE = mallLynxGroupLevel;
        MallLynxGroupLevel mallLynxGroupLevel2 = new MallLynxGroupLevel("SHARE_DATA", 1, "share_data");
        SHARE_DATA = mallLynxGroupLevel2;
        MallLynxGroupLevel mallLynxGroupLevel3 = new MallLynxGroupLevel("SHARE_DATA_WHITEBOARD", 2, "share_data_whiteboard");
        SHARE_DATA_WHITEBOARD = mallLynxGroupLevel3;
        MallLynxGroupLevel[] mallLynxGroupLevelArr = {mallLynxGroupLevel, mallLynxGroupLevel2, mallLynxGroupLevel3};
        $VALUES = mallLynxGroupLevelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mallLynxGroupLevelArr);
    }

    public static MallLynxGroupLevel valueOf(String str) {
        return (MallLynxGroupLevel) Enum.valueOf(MallLynxGroupLevel.class, str);
    }

    public MallLynxGroupLevel(String str, int i, String str2) {
        this.value = str2;
    }
}
