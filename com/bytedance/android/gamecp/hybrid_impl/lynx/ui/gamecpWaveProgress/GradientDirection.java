package com.bytedance.android.gamecp.hybrid_impl.lynx.ui.gamecpWaveProgress;

import X.C835410WjA;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class GradientDirection {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GradientDirection[] $VALUES;
    public static final C835410WjA Companion;
    public static final GradientDirection DIAGONAL_BOTTOM_LEFT_TO_TOP_RIGHT;
    public static final GradientDirection DIAGONAL_TOP_LEFT_TO_BOTTOM_RIGHT;
    public static final GradientDirection HORIZONTAL;
    public static final GradientDirection VERTICAL;
    public final int value;

    public static EnumEntries<GradientDirection> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static GradientDirection[] values() {
        return (GradientDirection[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0WjA] */
    static {
        GradientDirection gradientDirection = new GradientDirection("DIAGONAL_BOTTOM_LEFT_TO_TOP_RIGHT", 0, 0);
        DIAGONAL_BOTTOM_LEFT_TO_TOP_RIGHT = gradientDirection;
        GradientDirection gradientDirection2 = new GradientDirection("DIAGONAL_TOP_LEFT_TO_BOTTOM_RIGHT", 1, 1);
        DIAGONAL_TOP_LEFT_TO_BOTTOM_RIGHT = gradientDirection2;
        GradientDirection gradientDirection3 = new GradientDirection("HORIZONTAL", 2, 2);
        HORIZONTAL = gradientDirection3;
        GradientDirection gradientDirection4 = new GradientDirection("VERTICAL", 3, 3);
        VERTICAL = gradientDirection4;
        GradientDirection[] gradientDirectionArr = {gradientDirection, gradientDirection2, gradientDirection3, gradientDirection4};
        $VALUES = gradientDirectionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(gradientDirectionArr);
        Companion = new Object() { // from class: X.0WjA
        };
    }

    public static GradientDirection valueOf(String str) {
        return (GradientDirection) Enum.valueOf(GradientDirection.class, str);
    }

    public GradientDirection(String str, int i, int i2) {
        this.value = i2;
    }
}
