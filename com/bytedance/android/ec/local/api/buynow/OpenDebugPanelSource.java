package com.bytedance.android.ec.local.api.buynow;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class OpenDebugPanelSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OpenDebugPanelSource[] $VALUES;
    public static final OpenDebugPanelSource ANCHOR;
    public static final OpenDebugPanelSource BUYNOW;
    public static final OpenDebugPanelSource CART;
    public static final OpenDebugPanelSource FRONTIER;
    public static final OpenDebugPanelSource ORDER_LIST;
    public static final OpenDebugPanelSource SKU;
    public static final OpenDebugPanelSource SLICE;
    public static final OpenDebugPanelSource YATA;
    public final int index;

    public static EnumEntries<OpenDebugPanelSource> getEntries() {
        return $ENTRIES;
    }

    public final int getIndex() {
        return this.index;
    }

    public static OpenDebugPanelSource[] values() {
        return (OpenDebugPanelSource[]) $VALUES.clone();
    }

    static {
        OpenDebugPanelSource openDebugPanelSource = new OpenDebugPanelSource("YATA", 0, 0);
        YATA = openDebugPanelSource;
        OpenDebugPanelSource openDebugPanelSource2 = new OpenDebugPanelSource("SLICE", 1, 1);
        SLICE = openDebugPanelSource2;
        OpenDebugPanelSource openDebugPanelSource3 = new OpenDebugPanelSource("ORDER_LIST", 2, 2);
        ORDER_LIST = openDebugPanelSource3;
        OpenDebugPanelSource openDebugPanelSource4 = new OpenDebugPanelSource("CART", 3, 3);
        CART = openDebugPanelSource4;
        OpenDebugPanelSource openDebugPanelSource5 = new OpenDebugPanelSource("ANCHOR", 4, 4);
        ANCHOR = openDebugPanelSource5;
        OpenDebugPanelSource openDebugPanelSource6 = new OpenDebugPanelSource("BUYNOW", 5, 5);
        BUYNOW = openDebugPanelSource6;
        OpenDebugPanelSource openDebugPanelSource7 = new OpenDebugPanelSource("SKU", 6, 6);
        SKU = openDebugPanelSource7;
        OpenDebugPanelSource openDebugPanelSource8 = new OpenDebugPanelSource("FRONTIER", 7, 7);
        FRONTIER = openDebugPanelSource8;
        OpenDebugPanelSource[] openDebugPanelSourceArr = {openDebugPanelSource, openDebugPanelSource2, openDebugPanelSource3, openDebugPanelSource4, openDebugPanelSource5, openDebugPanelSource6, openDebugPanelSource7, openDebugPanelSource8};
        $VALUES = openDebugPanelSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(openDebugPanelSourceArr);
    }

    public static OpenDebugPanelSource valueOf(String str) {
        return (OpenDebugPanelSource) Enum.valueOf(OpenDebugPanelSource.class, str);
    }

    public OpenDebugPanelSource(String str, int i, int i2) {
        this.index = i2;
    }
}
