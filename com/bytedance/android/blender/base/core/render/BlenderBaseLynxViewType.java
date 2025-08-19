package com.bytedance.android.blender.base.core.render;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class BlenderBaseLynxViewType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BlenderBaseLynxViewType[] $VALUES;
    public static final BlenderBaseLynxViewType LynxAirView;
    public static final BlenderBaseLynxViewType LynxView;

    public static EnumEntries<BlenderBaseLynxViewType> getEntries() {
        return $ENTRIES;
    }

    public static BlenderBaseLynxViewType[] values() {
        return (BlenderBaseLynxViewType[]) $VALUES.clone();
    }

    static {
        BlenderBaseLynxViewType blenderBaseLynxViewType = new BlenderBaseLynxViewType("LynxView", 0);
        LynxView = blenderBaseLynxViewType;
        BlenderBaseLynxViewType blenderBaseLynxViewType2 = new BlenderBaseLynxViewType("LynxAirView", 1);
        LynxAirView = blenderBaseLynxViewType2;
        BlenderBaseLynxViewType[] blenderBaseLynxViewTypeArr = {blenderBaseLynxViewType, blenderBaseLynxViewType2};
        $VALUES = blenderBaseLynxViewTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(blenderBaseLynxViewTypeArr);
    }

    public static BlenderBaseLynxViewType valueOf(String str) {
        return (BlenderBaseLynxViewType) Enum.valueOf(BlenderBaseLynxViewType.class, str);
    }

    public BlenderBaseLynxViewType(String str, int i) {
    }
}
