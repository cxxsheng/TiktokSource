package com.bytedance.android.live.core.gl.primitive;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes32.dex */
public final class Axis {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Axis[] $VALUES;

    /* renamed from: X, reason: collision with root package name */
    public static final Axis f5742X;

    /* renamed from: Y, reason: collision with root package name */
    public static final Axis f5743Y;
    public static final Axis Z;

    public static EnumEntries<Axis> getEntries() {
        return $ENTRIES;
    }

    public static Axis[] values() {
        return (Axis[]) $VALUES.clone();
    }

    static {
        Axis axis = new Axis("X", 0);
        f5742X = axis;
        Axis axis2 = new Axis("Y", 1);
        f5743Y = axis2;
        Axis axis3 = new Axis("Z", 2);
        Z = axis3;
        Axis[] axisArr = {axis, axis2, axis3};
        $VALUES = axisArr;
        $ENTRIES = EnumEntriesKt.enumEntries(axisArr);
    }

    public static Axis valueOf(String str) {
        return (Axis) Enum.valueOf(Axis.class, str);
    }

    public Axis(String str, int i) {
    }
}
