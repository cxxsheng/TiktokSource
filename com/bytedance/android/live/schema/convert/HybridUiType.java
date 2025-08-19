package com.bytedance.android.live.schema.convert;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class HybridUiType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HybridUiType[] $VALUES;
    public static final HybridUiType FULLSCREEN;
    public static final HybridUiType POPUP;

    public static EnumEntries<HybridUiType> getEntries() {
        return $ENTRIES;
    }

    public static HybridUiType[] values() {
        return (HybridUiType[]) $VALUES.clone();
    }

    static {
        HybridUiType hybridUiType = new HybridUiType("FULLSCREEN", 0);
        FULLSCREEN = hybridUiType;
        HybridUiType hybridUiType2 = new HybridUiType("POPUP", 1);
        POPUP = hybridUiType2;
        HybridUiType[] hybridUiTypeArr = {hybridUiType, hybridUiType2};
        $VALUES = hybridUiTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(hybridUiTypeArr);
    }

    public static HybridUiType valueOf(String str) {
        return (HybridUiType) Enum.valueOf(HybridUiType.class, str);
    }

    public HybridUiType(String str, int i) {
    }
}
