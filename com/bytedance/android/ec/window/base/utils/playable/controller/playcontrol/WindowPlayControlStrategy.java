package com.bytedance.android.ec.window.base.utils.playable.controller.playcontrol;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class WindowPlayControlStrategy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WindowPlayControlStrategy[] $VALUES;
    public static final WindowPlayControlStrategy KEEP_LAST;
    public static final WindowPlayControlStrategy ORDER_FIRST;
    public static final WindowPlayControlStrategy ORDER_FIRST_IMAGE;

    public static EnumEntries<WindowPlayControlStrategy> getEntries() {
        return $ENTRIES;
    }

    public static WindowPlayControlStrategy[] values() {
        return (WindowPlayControlStrategy[]) $VALUES.clone();
    }

    static {
        WindowPlayControlStrategy windowPlayControlStrategy = new WindowPlayControlStrategy("ORDER_FIRST", 0);
        ORDER_FIRST = windowPlayControlStrategy;
        WindowPlayControlStrategy windowPlayControlStrategy2 = new WindowPlayControlStrategy("KEEP_LAST", 1);
        KEEP_LAST = windowPlayControlStrategy2;
        WindowPlayControlStrategy windowPlayControlStrategy3 = new WindowPlayControlStrategy("ORDER_FIRST_IMAGE", 2);
        ORDER_FIRST_IMAGE = windowPlayControlStrategy3;
        WindowPlayControlStrategy[] windowPlayControlStrategyArr = {windowPlayControlStrategy, windowPlayControlStrategy2, windowPlayControlStrategy3};
        $VALUES = windowPlayControlStrategyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(windowPlayControlStrategyArr);
    }

    public static WindowPlayControlStrategy valueOf(String str) {
        return (WindowPlayControlStrategy) Enum.valueOf(WindowPlayControlStrategy.class, str);
    }

    public WindowPlayControlStrategy(String str, int i) {
    }
}
