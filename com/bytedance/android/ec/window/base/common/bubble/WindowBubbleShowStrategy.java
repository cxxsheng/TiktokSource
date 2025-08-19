package com.bytedance.android.ec.window.base.common.bubble;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class WindowBubbleShowStrategy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WindowBubbleShowStrategy[] $VALUES;
    public static final WindowBubbleShowStrategy ALL_ONCE;
    public static final WindowBubbleShowStrategy ONE_BY_ONE;
    public static final WindowBubbleShowStrategy ONLY_ONE_ONCE;

    public static EnumEntries<WindowBubbleShowStrategy> getEntries() {
        return $ENTRIES;
    }

    public static WindowBubbleShowStrategy[] values() {
        return (WindowBubbleShowStrategy[]) $VALUES.clone();
    }

    static {
        WindowBubbleShowStrategy windowBubbleShowStrategy = new WindowBubbleShowStrategy("ONLY_ONE_ONCE", 0);
        ONLY_ONE_ONCE = windowBubbleShowStrategy;
        WindowBubbleShowStrategy windowBubbleShowStrategy2 = new WindowBubbleShowStrategy("ALL_ONCE", 1);
        ALL_ONCE = windowBubbleShowStrategy2;
        WindowBubbleShowStrategy windowBubbleShowStrategy3 = new WindowBubbleShowStrategy("ONE_BY_ONE", 2);
        ONE_BY_ONE = windowBubbleShowStrategy3;
        WindowBubbleShowStrategy[] windowBubbleShowStrategyArr = {windowBubbleShowStrategy, windowBubbleShowStrategy2, windowBubbleShowStrategy3};
        $VALUES = windowBubbleShowStrategyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(windowBubbleShowStrategyArr);
    }

    public static WindowBubbleShowStrategy valueOf(String str) {
        return (WindowBubbleShowStrategy) Enum.valueOf(WindowBubbleShowStrategy.class, str);
    }

    public WindowBubbleShowStrategy(String str, int i) {
    }
}
