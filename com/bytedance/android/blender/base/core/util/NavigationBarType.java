package com.bytedance.android.blender.base.core.util;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes46.dex */
public final class NavigationBarType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NavigationBarType[] $VALUES;
    public static final NavigationBarType CLASSIC;
    public static final NavigationBarType DOUBLE;
    public static final NavigationBarType GESTURES;
    public static final NavigationBarType GESTURES_THREE_STAGE;
    public static final NavigationBarType UNKNOWN;
    public final int type;

    public static EnumEntries<NavigationBarType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static NavigationBarType[] values() {
        return (NavigationBarType[]) $VALUES.clone();
    }

    static {
        NavigationBarType navigationBarType = new NavigationBarType("CLASSIC", 0, 0);
        CLASSIC = navigationBarType;
        NavigationBarType navigationBarType2 = new NavigationBarType("GESTURES", 1, 1);
        GESTURES = navigationBarType2;
        NavigationBarType navigationBarType3 = new NavigationBarType("GESTURES_THREE_STAGE", 2, 2);
        GESTURES_THREE_STAGE = navigationBarType3;
        NavigationBarType navigationBarType4 = new NavigationBarType("DOUBLE", 3, 3);
        DOUBLE = navigationBarType4;
        NavigationBarType navigationBarType5 = new NavigationBarType("UNKNOWN", 4, -1);
        UNKNOWN = navigationBarType5;
        NavigationBarType[] navigationBarTypeArr = {navigationBarType, navigationBarType2, navigationBarType3, navigationBarType4, navigationBarType5};
        $VALUES = navigationBarTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(navigationBarTypeArr);
    }

    public static NavigationBarType valueOf(String str) {
        return (NavigationBarType) Enum.valueOf(NavigationBarType.class, str);
    }

    public NavigationBarType(String str, int i, int i2) {
        this.type = i2;
    }
}
