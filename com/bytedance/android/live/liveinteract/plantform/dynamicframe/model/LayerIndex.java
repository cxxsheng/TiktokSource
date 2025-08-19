package com.bytedance.android.live.liveinteract.plantform.dynamicframe.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class LayerIndex {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LayerIndex[] $VALUES;
    public static final LayerIndex Background;
    public static final LayerIndex Biz;
    public static final LayerIndex Seat;

    public static EnumEntries<LayerIndex> getEntries() {
        return $ENTRIES;
    }

    public static LayerIndex[] values() {
        return (LayerIndex[]) $VALUES.clone();
    }

    static {
        LayerIndex layerIndex = new LayerIndex("Background", 0);
        Background = layerIndex;
        LayerIndex layerIndex2 = new LayerIndex("Seat", 1);
        Seat = layerIndex2;
        LayerIndex layerIndex3 = new LayerIndex("Biz", 2);
        Biz = layerIndex3;
        LayerIndex[] layerIndexArr = {layerIndex, layerIndex2, layerIndex3};
        $VALUES = layerIndexArr;
        $ENTRIES = EnumEntriesKt.enumEntries(layerIndexArr);
    }

    public static LayerIndex valueOf(String str) {
        return (LayerIndex) Enum.valueOf(LayerIndex.class, str);
    }

    public LayerIndex(String str, int i) {
    }
}
