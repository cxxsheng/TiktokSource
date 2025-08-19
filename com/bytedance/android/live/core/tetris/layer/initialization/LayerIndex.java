package com.bytedance.android.live.core.tetris.layer.initialization;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class LayerIndex {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LayerIndex[] $VALUES;
    public static final LayerIndex INDEX_0;
    public static final LayerIndex INDEX_1;
    public static final LayerIndex INDEX_10;
    public static final LayerIndex INDEX_11;
    public static final LayerIndex INDEX_12;
    public static final LayerIndex INDEX_2;
    public static final LayerIndex INDEX_3;
    public static final LayerIndex INDEX_4;
    public static final LayerIndex INDEX_5;
    public static final LayerIndex INDEX_6;
    public static final LayerIndex INDEX_7;
    public static final LayerIndex INDEX_8;
    public static final LayerIndex INDEX_9;
    public static final LayerIndex INDEX_SERVICE;
    public static final LayerIndex INDEX_UNKNOWN;
    public static final LayerIndex INDEX_XML;
    public final int index;

    public static EnumEntries<LayerIndex> getEntries() {
        return $ENTRIES;
    }

    public final int getIndex() {
        return this.index;
    }

    @Override // java.lang.Enum
    public String toString() {
        return String.valueOf(this.index);
    }

    public static LayerIndex[] values() {
        return (LayerIndex[]) $VALUES.clone();
    }

    static {
        LayerIndex layerIndex = new LayerIndex("INDEX_SERVICE", 0, -2);
        INDEX_SERVICE = layerIndex;
        LayerIndex layerIndex2 = new LayerIndex("INDEX_XML", 1, -1);
        INDEX_XML = layerIndex2;
        LayerIndex layerIndex3 = new LayerIndex("INDEX_0", 2, 0);
        INDEX_0 = layerIndex3;
        LayerIndex layerIndex4 = new LayerIndex("INDEX_1", 3, 1);
        INDEX_1 = layerIndex4;
        LayerIndex layerIndex5 = new LayerIndex("INDEX_2", 4, 2);
        INDEX_2 = layerIndex5;
        LayerIndex layerIndex6 = new LayerIndex("INDEX_3", 5, 3);
        INDEX_3 = layerIndex6;
        LayerIndex layerIndex7 = new LayerIndex("INDEX_4", 6, 4);
        INDEX_4 = layerIndex7;
        LayerIndex layerIndex8 = new LayerIndex("INDEX_5", 7, 5);
        INDEX_5 = layerIndex8;
        LayerIndex layerIndex9 = new LayerIndex("INDEX_6", 8, 6);
        INDEX_6 = layerIndex9;
        LayerIndex layerIndex10 = new LayerIndex("INDEX_7", 9, 7);
        INDEX_7 = layerIndex10;
        LayerIndex layerIndex11 = new LayerIndex("INDEX_8", 10, 8);
        INDEX_8 = layerIndex11;
        LayerIndex layerIndex12 = new LayerIndex("INDEX_9", 11, 9);
        INDEX_9 = layerIndex12;
        LayerIndex layerIndex13 = new LayerIndex("INDEX_10", 12, 10);
        INDEX_10 = layerIndex13;
        LayerIndex layerIndex14 = new LayerIndex("INDEX_11", 13, 11);
        INDEX_11 = layerIndex14;
        LayerIndex layerIndex15 = new LayerIndex("INDEX_12", 14, 12);
        INDEX_12 = layerIndex15;
        LayerIndex layerIndex16 = new LayerIndex("INDEX_UNKNOWN", 15, 100);
        INDEX_UNKNOWN = layerIndex16;
        LayerIndex[] layerIndexArr = {layerIndex, layerIndex2, layerIndex3, layerIndex4, layerIndex5, layerIndex6, layerIndex7, layerIndex8, layerIndex9, layerIndex10, layerIndex11, layerIndex12, layerIndex13, layerIndex14, layerIndex15, layerIndex16};
        $VALUES = layerIndexArr;
        $ENTRIES = EnumEntriesKt.enumEntries(layerIndexArr);
    }

    public static LayerIndex valueOf(String str) {
        return (LayerIndex) Enum.valueOf(LayerIndex.class, str);
    }

    public LayerIndex(String str, int i, int i2) {
        this.index = i2;
    }
}
