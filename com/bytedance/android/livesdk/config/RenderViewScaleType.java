package com.bytedance.android.livesdk.config;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class RenderViewScaleType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RenderViewScaleType[] $VALUES;
    public static final RenderViewScaleType HEIGHT_ALIGN;
    public static final RenderViewScaleType WIDTH_ALIGN;
    public final int value;

    public static EnumEntries<RenderViewScaleType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static RenderViewScaleType[] values() {
        return (RenderViewScaleType[]) $VALUES.clone();
    }

    static {
        RenderViewScaleType renderViewScaleType = new RenderViewScaleType("WIDTH_ALIGN", 0, 1);
        WIDTH_ALIGN = renderViewScaleType;
        RenderViewScaleType renderViewScaleType2 = new RenderViewScaleType("HEIGHT_ALIGN", 1, 2);
        HEIGHT_ALIGN = renderViewScaleType2;
        RenderViewScaleType[] renderViewScaleTypeArr = {renderViewScaleType, renderViewScaleType2};
        $VALUES = renderViewScaleTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(renderViewScaleTypeArr);
    }

    public static RenderViewScaleType valueOf(String str) {
        return (RenderViewScaleType) Enum.valueOf(RenderViewScaleType.class, str);
    }

    public RenderViewScaleType(String str, int i, int i2) {
        this.value = i2;
    }
}
