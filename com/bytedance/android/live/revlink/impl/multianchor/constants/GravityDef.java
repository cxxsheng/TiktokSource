package com.bytedance.android.live.revlink.impl.multianchor.constants;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class GravityDef {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GravityDef[] $VALUES;
    public static final GravityDef BOTTOM;
    public static final GravityDef CENTER_HORIZONTAL;
    public static final GravityDef LEFT;
    public static final GravityDef LEFT_TOP;
    public static final GravityDef NO_GRAVITY;
    public static final GravityDef RIGHT;
    public static final GravityDef TOP;

    public static EnumEntries<GravityDef> getEntries() {
        return $ENTRIES;
    }

    public static GravityDef[] values() {
        return (GravityDef[]) $VALUES.clone();
    }

    static {
        GravityDef gravityDef = new GravityDef("TOP", 0);
        TOP = gravityDef;
        GravityDef gravityDef2 = new GravityDef("BOTTOM", 1);
        BOTTOM = gravityDef2;
        GravityDef gravityDef3 = new GravityDef("CENTER_HORIZONTAL", 2);
        CENTER_HORIZONTAL = gravityDef3;
        GravityDef gravityDef4 = new GravityDef("LEFT", 3);
        LEFT = gravityDef4;
        GravityDef gravityDef5 = new GravityDef("RIGHT", 4);
        RIGHT = gravityDef5;
        GravityDef gravityDef6 = new GravityDef("LEFT_TOP", 5);
        LEFT_TOP = gravityDef6;
        GravityDef gravityDef7 = new GravityDef("NO_GRAVITY", 6);
        NO_GRAVITY = gravityDef7;
        GravityDef[] gravityDefArr = {gravityDef, gravityDef2, gravityDef3, gravityDef4, gravityDef5, gravityDef6, gravityDef7};
        $VALUES = gravityDefArr;
        $ENTRIES = EnumEntriesKt.enumEntries(gravityDefArr);
    }

    public static GravityDef valueOf(String str) {
        return (GravityDef) Enum.valueOf(GravityDef.class, str);
    }

    public GravityDef(String str, int i) {
    }
}
