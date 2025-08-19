package com.bytedance.android.ec.window.base.shop.screenAdapt.unit;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes46.dex */
public final class WindowSubunits {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WindowSubunits[] $VALUES;
    public static final WindowSubunits IN;
    public static final WindowSubunits MM;
    public static final WindowSubunits NONE;
    public static final WindowSubunits PT;

    public static EnumEntries<WindowSubunits> getEntries() {
        return $ENTRIES;
    }

    public static WindowSubunits[] values() {
        return (WindowSubunits[]) $VALUES.clone();
    }

    static {
        WindowSubunits windowSubunits = new WindowSubunits("NONE", 0);
        NONE = windowSubunits;
        WindowSubunits windowSubunits2 = new WindowSubunits("PT", 1);
        PT = windowSubunits2;
        WindowSubunits windowSubunits3 = new WindowSubunits("IN", 2);
        IN = windowSubunits3;
        WindowSubunits windowSubunits4 = new WindowSubunits("MM", 3);
        MM = windowSubunits4;
        WindowSubunits[] windowSubunitsArr = {windowSubunits, windowSubunits2, windowSubunits3, windowSubunits4};
        $VALUES = windowSubunitsArr;
        $ENTRIES = EnumEntriesKt.enumEntries(windowSubunitsArr);
    }

    public static WindowSubunits valueOf(String str) {
        return (WindowSubunits) Enum.valueOf(WindowSubunits.class, str);
    }

    public WindowSubunits(String str, int i) {
    }
}
