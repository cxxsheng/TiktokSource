package com.bytedance.android.ec.window.base.widget;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class WindowSnapStrategy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WindowSnapStrategy[] $VALUES;
    public static final WindowSnapStrategy DEFAULT;
    public static final WindowSnapStrategy EASY;
    public static final WindowSnapStrategy HARD;
    public final float bottomUp;
    public final float topDown;

    public static EnumEntries<WindowSnapStrategy> getEntries() {
        return $ENTRIES;
    }

    public final float getBottomUp() {
        return this.bottomUp;
    }

    public final float getTopDown() {
        return this.topDown;
    }

    public static WindowSnapStrategy[] values() {
        return (WindowSnapStrategy[]) $VALUES.clone();
    }

    static {
        WindowSnapStrategy windowSnapStrategy = new WindowSnapStrategy(0.1f, 0.1f, 0, "EASY");
        EASY = windowSnapStrategy;
        WindowSnapStrategy windowSnapStrategy2 = new WindowSnapStrategy(0.5f, 0.5f, 1, "DEFAULT");
        DEFAULT = windowSnapStrategy2;
        WindowSnapStrategy windowSnapStrategy3 = new WindowSnapStrategy(0.8f, 0.8f, 2, "HARD");
        HARD = windowSnapStrategy3;
        WindowSnapStrategy[] windowSnapStrategyArr = {windowSnapStrategy, windowSnapStrategy2, windowSnapStrategy3};
        $VALUES = windowSnapStrategyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(windowSnapStrategyArr);
    }

    public static WindowSnapStrategy valueOf(String str) {
        return (WindowSnapStrategy) Enum.valueOf(WindowSnapStrategy.class, str);
    }

    public WindowSnapStrategy(float f, float f2, int i, String str) {
        this.topDown = f;
        this.bottomUp = f2;
    }
}
