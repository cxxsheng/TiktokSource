package com.bytedance.android.live.broadcast.preview.widgetloadstrategy;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class PreviewWidgetPriority {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PreviewWidgetPriority[] $VALUES;
    public static final PreviewWidgetPriority P0;
    public static final PreviewWidgetPriority POTHER;
    public final int value;

    public static EnumEntries<PreviewWidgetPriority> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PreviewWidgetPriority[] values() {
        return (PreviewWidgetPriority[]) $VALUES.clone();
    }

    static {
        PreviewWidgetPriority previewWidgetPriority = new PreviewWidgetPriority("P0", 0, 999);
        P0 = previewWidgetPriority;
        PreviewWidgetPriority previewWidgetPriority2 = new PreviewWidgetPriority("POTHER", 1, 99);
        POTHER = previewWidgetPriority2;
        PreviewWidgetPriority[] previewWidgetPriorityArr = {previewWidgetPriority, previewWidgetPriority2};
        $VALUES = previewWidgetPriorityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(previewWidgetPriorityArr);
    }

    public static PreviewWidgetPriority valueOf(String str) {
        return (PreviewWidgetPriority) Enum.valueOf(PreviewWidgetPriority.class, str);
    }

    public PreviewWidgetPriority(String str, int i, int i2) {
        this.value = i2;
    }
}
