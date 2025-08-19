package com.bytedance.android.livesdk.interactivity.zdanmaku.attributes;

import X.InterfaceC775090ULw;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class Colorful implements InterfaceC775090ULw {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Colorful[] $VALUES;
    public static final Colorful Multi;
    public static final Colorful Single;

    public static EnumEntries<Colorful> getEntries() {
        return $ENTRIES;
    }

    public static Colorful[] values() {
        return (Colorful[]) $VALUES.clone();
    }

    static {
        Colorful colorful = new Colorful("Single", 0);
        Single = colorful;
        Colorful colorful2 = new Colorful("Multi", 1);
        Multi = colorful2;
        Colorful[] colorfulArr = {colorful, colorful2};
        $VALUES = colorfulArr;
        $ENTRIES = EnumEntriesKt.enumEntries(colorfulArr);
    }

    public static Colorful valueOf(String str) {
        return (Colorful) Enum.valueOf(Colorful.class, str);
    }

    public Colorful(String str, int i) {
    }
}
