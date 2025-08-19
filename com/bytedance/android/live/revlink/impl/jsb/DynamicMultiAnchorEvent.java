package com.bytedance.android.live.revlink.impl.jsb;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class DynamicMultiAnchorEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DynamicMultiAnchorEvent[] $VALUES;
    public static final DynamicMultiAnchorEvent InterComment;
    public static final DynamicMultiAnchorEvent MultiWindowClick;
    public static final DynamicMultiAnchorEvent Mute;
    public static final DynamicMultiAnchorEvent NeedExtraView;
    public static final DynamicMultiAnchorEvent Unknown;
    public static final DynamicMultiAnchorEvent WindowClick;

    public static EnumEntries<DynamicMultiAnchorEvent> getEntries() {
        return $ENTRIES;
    }

    public static DynamicMultiAnchorEvent[] values() {
        return (DynamicMultiAnchorEvent[]) $VALUES.clone();
    }

    static {
        DynamicMultiAnchorEvent dynamicMultiAnchorEvent = new DynamicMultiAnchorEvent("Unknown", 0);
        Unknown = dynamicMultiAnchorEvent;
        DynamicMultiAnchorEvent dynamicMultiAnchorEvent2 = new DynamicMultiAnchorEvent("Mute", 1);
        Mute = dynamicMultiAnchorEvent2;
        DynamicMultiAnchorEvent dynamicMultiAnchorEvent3 = new DynamicMultiAnchorEvent("WindowClick", 2);
        WindowClick = dynamicMultiAnchorEvent3;
        DynamicMultiAnchorEvent dynamicMultiAnchorEvent4 = new DynamicMultiAnchorEvent("InterComment", 3);
        InterComment = dynamicMultiAnchorEvent4;
        DynamicMultiAnchorEvent dynamicMultiAnchorEvent5 = new DynamicMultiAnchorEvent("NeedExtraView", 4);
        NeedExtraView = dynamicMultiAnchorEvent5;
        DynamicMultiAnchorEvent dynamicMultiAnchorEvent6 = new DynamicMultiAnchorEvent("MultiWindowClick", 5);
        MultiWindowClick = dynamicMultiAnchorEvent6;
        DynamicMultiAnchorEvent[] dynamicMultiAnchorEventArr = {dynamicMultiAnchorEvent, dynamicMultiAnchorEvent2, dynamicMultiAnchorEvent3, dynamicMultiAnchorEvent4, dynamicMultiAnchorEvent5, dynamicMultiAnchorEvent6};
        $VALUES = dynamicMultiAnchorEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dynamicMultiAnchorEventArr);
    }

    public static DynamicMultiAnchorEvent valueOf(String str) {
        return (DynamicMultiAnchorEvent) Enum.valueOf(DynamicMultiAnchorEvent.class, str);
    }

    public DynamicMultiAnchorEvent(String str, int i) {
    }
}
