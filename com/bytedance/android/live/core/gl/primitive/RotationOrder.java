package com.bytedance.android.live.core.gl.primitive;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes32.dex */
public final class RotationOrder {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RotationOrder[] $VALUES;
    public static final RotationOrder XYZ;
    public static final RotationOrder XZY;
    public static final RotationOrder YXZ;
    public static final RotationOrder YZX;
    public static final RotationOrder ZXY;
    public static final RotationOrder ZYX;

    public static EnumEntries<RotationOrder> getEntries() {
        return $ENTRIES;
    }

    public static RotationOrder[] values() {
        return (RotationOrder[]) $VALUES.clone();
    }

    static {
        RotationOrder rotationOrder = new RotationOrder("XYZ", 0);
        XYZ = rotationOrder;
        RotationOrder rotationOrder2 = new RotationOrder("XZY", 1);
        XZY = rotationOrder2;
        RotationOrder rotationOrder3 = new RotationOrder("YXZ", 2);
        YXZ = rotationOrder3;
        RotationOrder rotationOrder4 = new RotationOrder("YZX", 3);
        YZX = rotationOrder4;
        RotationOrder rotationOrder5 = new RotationOrder("ZXY", 4);
        ZXY = rotationOrder5;
        RotationOrder rotationOrder6 = new RotationOrder("ZYX", 5);
        ZYX = rotationOrder6;
        RotationOrder[] rotationOrderArr = {rotationOrder, rotationOrder2, rotationOrder3, rotationOrder4, rotationOrder5, rotationOrder6};
        $VALUES = rotationOrderArr;
        $ENTRIES = EnumEntriesKt.enumEntries(rotationOrderArr);
    }

    public static RotationOrder valueOf(String str) {
        return (RotationOrder) Enum.valueOf(RotationOrder.class, str);
    }

    public RotationOrder(String str, int i) {
    }
}
