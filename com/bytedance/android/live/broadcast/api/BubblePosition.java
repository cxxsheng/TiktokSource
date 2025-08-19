package com.bytedance.android.live.broadcast.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class BubblePosition {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BubblePosition[] $VALUES;
    public static final BubblePosition Bottom;
    public static final BubblePosition Top;

    public static EnumEntries<BubblePosition> getEntries() {
        return $ENTRIES;
    }

    public static BubblePosition[] values() {
        return (BubblePosition[]) $VALUES.clone();
    }

    static {
        BubblePosition bubblePosition = new BubblePosition("Bottom", 0);
        Bottom = bubblePosition;
        BubblePosition bubblePosition2 = new BubblePosition("Top", 1);
        Top = bubblePosition2;
        BubblePosition[] bubblePositionArr = {bubblePosition, bubblePosition2};
        $VALUES = bubblePositionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(bubblePositionArr);
    }

    public static BubblePosition valueOf(String str) {
        return (BubblePosition) Enum.valueOf(BubblePosition.class, str);
    }

    public BubblePosition(String str, int i) {
    }
}
