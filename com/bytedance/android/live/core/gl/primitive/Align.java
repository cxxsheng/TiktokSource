package com.bytedance.android.live.core.gl.primitive;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes50.dex */
public abstract class Align {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Align[] $VALUES;
    public static final Align CENTER;
    public static final Align CENTER_BOTTOM;
    public static final Align CENTER_LEFT;
    public static final Align CENTER_RIGHT;
    public static final Align CENTER_TOP;
    public static final Align LEFT_BOTTOM;
    public static final Align LEFT_TOP;
    public static final Align RIGHT_BOTTOM;
    public static final Align RIGHT_TOP;

    public Align() {
        throw null;
    }

    public static EnumEntries<Align> getEntries() {
        return $ENTRIES;
    }

    public abstract float getBottomMargin(float f);

    public abstract float getLeftMargin(float f);

    public abstract float getRightMargin(float f);

    public abstract float getTopMargin(float f);

    public static Align[] values() {
        return (Align[]) $VALUES.clone();
    }

    static {
        Align align = new Align("CENTER", 0) { // from class: com.bytedance.android.live.core.gl.primitive.Align.CENTER
            @Override // com.bytedance.android.live.core.gl.primitive.Align
            public float getBottomMargin(float f) {
                return f / 2.0f;
            }

            @Override // com.bytedance.android.live.core.gl.primitive.Align
            public float getLeftMargin(float f) {
                return f / 2.0f;
            }

            @Override // com.bytedance.android.live.core.gl.primitive.Align
            public float getRightMargin(float f) {
                return f / 2.0f;
            }

            @Override // com.bytedance.android.live.core.gl.primitive.Align
            public float getTopMargin(float f) {
                return f / 2.0f;
            }
        };
        CENTER = align;
        Align align2 = new Align("CENTER_TOP", 1) { // from class: com.bytedance.android.live.core.gl.primitive.Align.CENTER_TOP
            @Override // com.bytedance.android.live.core.gl.primitive.Align
            public float getBottomMargin(float f) {
                return f;
            }

            @Override // com.bytedance.android.live.core.gl.primitive.Align
            public float getLeftMargin(float f) {
                return f / 2.0f;
            }

            @Override // com.bytedance.android.live.core.gl.primitive.Align
            public float getRightMargin(float f) {
                return f / 2.0f;
            }

            @Override // com.bytedance.android.live.core.gl.primitive.Align
            public float getTopMargin(float f) {
                return 0.0f;
            }
        };
        CENTER_TOP = align2;
        Align align3 = new Align("CENTER_BOTTOM", 2) { // from class: com.bytedance.android.live.core.gl.primitive.Align.CENTER_BOTTOM
            @Override // com.bytedance.android.live.core.gl.primitive.Align
            public float getBottomMargin(float f) {
                return 0.0f;
            }

            @Override // com.bytedance.android.live.core.gl.primitive.Align
            public float getLeftMargin(float f) {
                return f / 2.0f;
            }

            @Override // com.bytedance.android.live.core.gl.primitive.Align
            public float getRightMargin(float f) {
                return f / 2.0f;
            }

            @Override // com.bytedance.android.live.core.gl.primitive.Align
            public float getTopMargin(float f) {
                return f;
            }
        };
        CENTER_BOTTOM = align3;
        Align align4 = new Align("CENTER_LEFT", 3) { // from class: com.bytedance.android.live.core.gl.primitive.Align.CENTER_LEFT
            @Override // com.bytedance.android.live.core.gl.primitive.Align
            public float getBottomMargin(float f) {
                return f / 2.0f;
            }

            @Override // com.bytedance.android.live.core.gl.primitive.Align
            public float getLeftMargin(float f) {
                return 0.0f;
            }

            @Override // com.bytedance.android.live.core.gl.primitive.Align
            public float getRightMargin(float f) {
                return f;
            }

            @Override // com.bytedance.android.live.core.gl.primitive.Align
            public float getTopMargin(float f) {
                return f / 2.0f;
            }
        };
        CENTER_LEFT = align4;
        Align align5 = new Align("CENTER_RIGHT", 4) { // from class: com.bytedance.android.live.core.gl.primitive.Align.CENTER_RIGHT
            @Override // com.bytedance.android.live.core.gl.primitive.Align
            public float getBottomMargin(float f) {
                return f / 2.0f;
            }

            @Override // com.bytedance.android.live.core.gl.primitive.Align
            public float getLeftMargin(float f) {
                return f;
            }

            @Override // com.bytedance.android.live.core.gl.primitive.Align
            public float getRightMargin(float f) {
                return 0.0f;
            }

            @Override // com.bytedance.android.live.core.gl.primitive.Align
            public float getTopMargin(float f) {
                return f / 2.0f;
            }
        };
        CENTER_RIGHT = align5;
        Align align6 = new Align("LEFT_TOP", 5) { // from class: com.bytedance.android.live.core.gl.primitive.Align.LEFT_TOP
            @Override // com.bytedance.android.live.core.gl.primitive.Align
            public float getBottomMargin(float f) {
                return f;
            }

            @Override // com.bytedance.android.live.core.gl.primitive.Align
            public float getLeftMargin(float f) {
                return 0.0f;
            }

            @Override // com.bytedance.android.live.core.gl.primitive.Align
            public float getRightMargin(float f) {
                return f;
            }

            @Override // com.bytedance.android.live.core.gl.primitive.Align
            public float getTopMargin(float f) {
                return 0.0f;
            }
        };
        LEFT_TOP = align6;
        Align align7 = new Align("LEFT_BOTTOM", 6) { // from class: com.bytedance.android.live.core.gl.primitive.Align.LEFT_BOTTOM
            @Override // com.bytedance.android.live.core.gl.primitive.Align
            public float getBottomMargin(float f) {
                return 0.0f;
            }

            @Override // com.bytedance.android.live.core.gl.primitive.Align
            public float getLeftMargin(float f) {
                return 0.0f;
            }

            @Override // com.bytedance.android.live.core.gl.primitive.Align
            public float getRightMargin(float f) {
                return f;
            }

            @Override // com.bytedance.android.live.core.gl.primitive.Align
            public float getTopMargin(float f) {
                return f;
            }
        };
        LEFT_BOTTOM = align7;
        Align align8 = new Align("RIGHT_TOP", 7) { // from class: com.bytedance.android.live.core.gl.primitive.Align.RIGHT_TOP
            @Override // com.bytedance.android.live.core.gl.primitive.Align
            public float getBottomMargin(float f) {
                return f;
            }

            @Override // com.bytedance.android.live.core.gl.primitive.Align
            public float getLeftMargin(float f) {
                return f;
            }

            @Override // com.bytedance.android.live.core.gl.primitive.Align
            public float getRightMargin(float f) {
                return 0.0f;
            }

            @Override // com.bytedance.android.live.core.gl.primitive.Align
            public float getTopMargin(float f) {
                return 0.0f;
            }
        };
        RIGHT_TOP = align8;
        Align align9 = new Align("RIGHT_BOTTOM", 8) { // from class: com.bytedance.android.live.core.gl.primitive.Align.RIGHT_BOTTOM
            @Override // com.bytedance.android.live.core.gl.primitive.Align
            public float getBottomMargin(float f) {
                return 0.0f;
            }

            @Override // com.bytedance.android.live.core.gl.primitive.Align
            public float getLeftMargin(float f) {
                return f;
            }

            @Override // com.bytedance.android.live.core.gl.primitive.Align
            public float getRightMargin(float f) {
                return 0.0f;
            }

            @Override // com.bytedance.android.live.core.gl.primitive.Align
            public float getTopMargin(float f) {
                return f;
            }
        };
        RIGHT_BOTTOM = align9;
        Align[] alignArr = {align, align2, align3, align4, align5, align6, align7, align8, align9};
        $VALUES = alignArr;
        $ENTRIES = EnumEntriesKt.enumEntries(alignArr);
    }

    public static Align valueOf(String str) {
        return (Align) Enum.valueOf(Align.class, str);
    }

    public Align(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
    }
}
