package com.bytedance.android.ec.store.widget;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SnapStrategy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SnapStrategy[] $VALUES;
    public static final SnapStrategy DEFAULT;
    public static final SnapStrategy EASY;
    public static final SnapStrategy HARD;
    public final float bottomUp;
    public final float topDown;

    public static EnumEntries<SnapStrategy> getEntries() {
        return $ENTRIES;
    }

    public final float getBottomUp() {
        return this.bottomUp;
    }

    public final float getTopDown() {
        return this.topDown;
    }

    public static SnapStrategy[] values() {
        return (SnapStrategy[]) $VALUES.clone();
    }

    static {
        SnapStrategy snapStrategy = new SnapStrategy(0.1f, 0.1f, 0, "EASY");
        EASY = snapStrategy;
        SnapStrategy snapStrategy2 = new SnapStrategy(0.5f, 0.5f, 1, "DEFAULT");
        DEFAULT = snapStrategy2;
        SnapStrategy snapStrategy3 = new SnapStrategy(0.8f, 0.8f, 2, "HARD");
        HARD = snapStrategy3;
        SnapStrategy[] snapStrategyArr = {snapStrategy, snapStrategy2, snapStrategy3};
        $VALUES = snapStrategyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(snapStrategyArr);
    }

    public static SnapStrategy valueOf(String str) {
        return (SnapStrategy) Enum.valueOf(SnapStrategy.class, str);
    }

    public SnapStrategy(float f, float f2, int i, String str) {
        this.topDown = f;
        this.bottomUp = f2;
    }
}
