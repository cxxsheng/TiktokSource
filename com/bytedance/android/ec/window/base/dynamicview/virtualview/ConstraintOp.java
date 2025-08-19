package com.bytedance.android.ec.window.base.dynamicview.virtualview;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.reflect.KMutableProperty1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes40.dex */
public final class ConstraintOp {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ConstraintOp[] $VALUES;
    public static final ConstraintOp BASELINE_TO_BASELINE;
    public static final ConstraintOp BOTTOM_TO_BOTTOM;
    public static final ConstraintOp BOTTOM_TO_TOP;
    public static final ConstraintOp END_TO_END;
    public static final ConstraintOp END_TO_START;
    public static final ConstraintOp LEFT_TO_LEFT;
    public static final ConstraintOp LEFT_TO_RIGHT;
    public static final ConstraintOp RIGHT_TO_LEFT;
    public static final ConstraintOp RIGHT_TO_RIGHT;
    public static final ConstraintOp START_TO_END;
    public static final ConstraintOp START_TO_START;
    public static final ConstraintOp TOP_TO_BOTTOM;
    public static final ConstraintOp TOP_TO_TOP;
    public final String id;
    public final KMutableProperty1<ConstraintLayout.LayoutParams, Integer> targetField;

    public static EnumEntries<ConstraintOp> getEntries() {
        return $ENTRIES;
    }

    public final String getId() {
        return this.id;
    }

    public final KMutableProperty1<ConstraintLayout.LayoutParams, Integer> getTargetField() {
        return this.targetField;
    }

    public static ConstraintOp[] values() {
        return (ConstraintOp[]) $VALUES.clone();
    }

    static {
        ConstraintOp constraintOp = new ConstraintOp("LEFT_TO_LEFT", 0, "left_to_left", new MutablePropertyReference1Impl() { // from class: com.bytedance.android.ec.window.base.dynamicview.virtualview.ConstraintOp.1
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((ConstraintLayout.LayoutParams) obj).leftToLeft);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ConstraintLayout.LayoutParams) obj).leftToLeft = ((Number) obj2).intValue();
            }
        });
        LEFT_TO_LEFT = constraintOp;
        ConstraintOp constraintOp2 = new ConstraintOp("LEFT_TO_RIGHT", 1, "left_to_right", new MutablePropertyReference1Impl() { // from class: com.bytedance.android.ec.window.base.dynamicview.virtualview.ConstraintOp.2
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((ConstraintLayout.LayoutParams) obj).leftToRight);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ConstraintLayout.LayoutParams) obj).leftToRight = ((Number) obj2).intValue();
            }
        });
        LEFT_TO_RIGHT = constraintOp2;
        ConstraintOp constraintOp3 = new ConstraintOp("TOP_TO_TOP", 2, "top_to_top", new MutablePropertyReference1Impl() { // from class: com.bytedance.android.ec.window.base.dynamicview.virtualview.ConstraintOp.3
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((ConstraintLayout.LayoutParams) obj).topToTop);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ConstraintLayout.LayoutParams) obj).topToTop = ((Number) obj2).intValue();
            }
        });
        TOP_TO_TOP = constraintOp3;
        ConstraintOp constraintOp4 = new ConstraintOp("TOP_TO_BOTTOM", 3, "top_to_bottom", new MutablePropertyReference1Impl() { // from class: com.bytedance.android.ec.window.base.dynamicview.virtualview.ConstraintOp.4
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((ConstraintLayout.LayoutParams) obj).topToBottom);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ConstraintLayout.LayoutParams) obj).topToBottom = ((Number) obj2).intValue();
            }
        });
        TOP_TO_BOTTOM = constraintOp4;
        ConstraintOp constraintOp5 = new ConstraintOp("RIGHT_TO_LEFT", 4, "right_to_left", new MutablePropertyReference1Impl() { // from class: com.bytedance.android.ec.window.base.dynamicview.virtualview.ConstraintOp.5
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((ConstraintLayout.LayoutParams) obj).rightToLeft);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ConstraintLayout.LayoutParams) obj).rightToLeft = ((Number) obj2).intValue();
            }
        });
        RIGHT_TO_LEFT = constraintOp5;
        ConstraintOp constraintOp6 = new ConstraintOp("RIGHT_TO_RIGHT", 5, "right_to_right", new MutablePropertyReference1Impl() { // from class: com.bytedance.android.ec.window.base.dynamicview.virtualview.ConstraintOp.6
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((ConstraintLayout.LayoutParams) obj).rightToRight);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ConstraintLayout.LayoutParams) obj).rightToRight = ((Number) obj2).intValue();
            }
        });
        RIGHT_TO_RIGHT = constraintOp6;
        ConstraintOp constraintOp7 = new ConstraintOp("BOTTOM_TO_TOP", 6, "bottom_to_top", new MutablePropertyReference1Impl() { // from class: com.bytedance.android.ec.window.base.dynamicview.virtualview.ConstraintOp.7
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((ConstraintLayout.LayoutParams) obj).bottomToTop);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ConstraintLayout.LayoutParams) obj).bottomToTop = ((Number) obj2).intValue();
            }
        });
        BOTTOM_TO_TOP = constraintOp7;
        ConstraintOp constraintOp8 = new ConstraintOp("BOTTOM_TO_BOTTOM", 7, "bottom_to_bottom", new MutablePropertyReference1Impl() { // from class: com.bytedance.android.ec.window.base.dynamicview.virtualview.ConstraintOp.8
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((ConstraintLayout.LayoutParams) obj).bottomToBottom);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ConstraintLayout.LayoutParams) obj).bottomToBottom = ((Number) obj2).intValue();
            }
        });
        BOTTOM_TO_BOTTOM = constraintOp8;
        ConstraintOp constraintOp9 = new ConstraintOp("START_TO_START", 8, "start_to_start", new MutablePropertyReference1Impl() { // from class: com.bytedance.android.ec.window.base.dynamicview.virtualview.ConstraintOp.9
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((ConstraintLayout.LayoutParams) obj).startToStart);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ConstraintLayout.LayoutParams) obj).startToStart = ((Number) obj2).intValue();
            }
        });
        START_TO_START = constraintOp9;
        ConstraintOp constraintOp10 = new ConstraintOp("START_TO_END", 9, "start_to_end", new MutablePropertyReference1Impl() { // from class: com.bytedance.android.ec.window.base.dynamicview.virtualview.ConstraintOp.10
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((ConstraintLayout.LayoutParams) obj).startToEnd);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ConstraintLayout.LayoutParams) obj).startToEnd = ((Number) obj2).intValue();
            }
        });
        START_TO_END = constraintOp10;
        ConstraintOp constraintOp11 = new ConstraintOp("END_TO_START", 10, "end_to_start", new MutablePropertyReference1Impl() { // from class: com.bytedance.android.ec.window.base.dynamicview.virtualview.ConstraintOp.11
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((ConstraintLayout.LayoutParams) obj).endToStart);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ConstraintLayout.LayoutParams) obj).endToStart = ((Number) obj2).intValue();
            }
        });
        END_TO_START = constraintOp11;
        ConstraintOp constraintOp12 = new ConstraintOp("END_TO_END", 11, "end_to_end", new MutablePropertyReference1Impl() { // from class: com.bytedance.android.ec.window.base.dynamicview.virtualview.ConstraintOp.12
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((ConstraintLayout.LayoutParams) obj).endToEnd);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ConstraintLayout.LayoutParams) obj).endToEnd = ((Number) obj2).intValue();
            }
        });
        END_TO_END = constraintOp12;
        ConstraintOp constraintOp13 = new ConstraintOp("BASELINE_TO_BASELINE", 12, "baseline_to_baseline", new MutablePropertyReference1Impl() { // from class: com.bytedance.android.ec.window.base.dynamicview.virtualview.ConstraintOp.13
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((ConstraintLayout.LayoutParams) obj).baselineToBaseline);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ConstraintLayout.LayoutParams) obj).baselineToBaseline = ((Number) obj2).intValue();
            }
        });
        BASELINE_TO_BASELINE = constraintOp13;
        ConstraintOp[] constraintOpArr = {constraintOp, constraintOp2, constraintOp3, constraintOp4, constraintOp5, constraintOp6, constraintOp7, constraintOp8, constraintOp9, constraintOp10, constraintOp11, constraintOp12, constraintOp13};
        $VALUES = constraintOpArr;
        $ENTRIES = EnumEntriesKt.enumEntries(constraintOpArr);
    }

    public static ConstraintOp valueOf(String str) {
        return (ConstraintOp) Enum.valueOf(ConstraintOp.class, str);
    }

    public ConstraintOp(String str, int i, String str2, MutablePropertyReference1Impl mutablePropertyReference1Impl) {
        this.id = str2;
        this.targetField = mutablePropertyReference1Impl;
    }
}
