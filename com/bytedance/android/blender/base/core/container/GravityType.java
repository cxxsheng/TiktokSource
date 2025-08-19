package com.bytedance.android.blender.base.core.container;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class GravityType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GravityType[] $VALUES;
    public static final GravityType BOTTOM;
    public static final GravityType CENTER;
    public static final GravityType END;
    public static final GravityType RIGHT;
    public final int clientValue;
    public final String value;

    public static EnumEntries<GravityType> getEntries() {
        return $ENTRIES;
    }

    public final int getClientValue() {
        return this.clientValue;
    }

    public final String getValue() {
        return this.value;
    }

    public static GravityType[] values() {
        return (GravityType[]) $VALUES.clone();
    }

    static {
        GravityType gravityType = new GravityType("CENTER", 0, "center", 17);
        CENTER = gravityType;
        GravityType gravityType2 = new GravityType("BOTTOM", 1, "bottom", 80);
        BOTTOM = gravityType2;
        GravityType gravityType3 = new GravityType("RIGHT", 2, "right", 5);
        RIGHT = gravityType3;
        GravityType gravityType4 = new GravityType("END", 3, "end", 8388613);
        END = gravityType4;
        GravityType[] gravityTypeArr = {gravityType, gravityType2, gravityType3, gravityType4};
        $VALUES = gravityTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(gravityTypeArr);
    }

    public static GravityType valueOf(String str) {
        return (GravityType) Enum.valueOf(GravityType.class, str);
    }

    public GravityType(String str, int i, String str2, int i2) {
        this.value = str2;
        this.clientValue = i2;
    }
}
