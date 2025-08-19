package com.bytedance.android.live.revlink.impl.behavior;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class IconResMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IconResMode[] $VALUES;
    public static final IconResMode DRAWABLE;
    public static final IconResMode IMAGE_MODEL;

    public static EnumEntries<IconResMode> getEntries() {
        return $ENTRIES;
    }

    public static IconResMode[] values() {
        return (IconResMode[]) $VALUES.clone();
    }

    static {
        IconResMode iconResMode = new IconResMode("IMAGE_MODEL", 0);
        IMAGE_MODEL = iconResMode;
        IconResMode iconResMode2 = new IconResMode("DRAWABLE", 1);
        DRAWABLE = iconResMode2;
        IconResMode[] iconResModeArr = {iconResMode, iconResMode2};
        $VALUES = iconResModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iconResModeArr);
    }

    public static IconResMode valueOf(String str) {
        return (IconResMode) Enum.valueOf(IconResMode.class, str);
    }

    public IconResMode(String str, int i) {
    }
}
