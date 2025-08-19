package com.bytedance.android.livesdk.end;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class WindowCardType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WindowCardType[] $VALUES;
    public static final WindowCardType NO_COMPONENT;
    public static final WindowCardType SECURITY_CARD;
    public static final WindowCardType SHOP_CARD;
    public static final WindowCardType VIP_END;
    public static final WindowCardType WINDOW_RANK;
    public final long type;

    public static EnumEntries<WindowCardType> getEntries() {
        return $ENTRIES;
    }

    public final long getType() {
        return this.type;
    }

    public static WindowCardType[] values() {
        return (WindowCardType[]) $VALUES.clone();
    }

    static {
        WindowCardType windowCardType = new WindowCardType("NO_COMPONENT", 0, 0L);
        NO_COMPONENT = windowCardType;
        WindowCardType windowCardType2 = new WindowCardType("WINDOW_RANK", 1, 1L);
        WINDOW_RANK = windowCardType2;
        WindowCardType windowCardType3 = new WindowCardType("SHOP_CARD", 2, 2L);
        SHOP_CARD = windowCardType3;
        WindowCardType windowCardType4 = new WindowCardType("SECURITY_CARD", 3, 3L);
        SECURITY_CARD = windowCardType4;
        WindowCardType windowCardType5 = new WindowCardType("VIP_END", 4, 4L);
        VIP_END = windowCardType5;
        WindowCardType[] windowCardTypeArr = {windowCardType, windowCardType2, windowCardType3, windowCardType4, windowCardType5};
        $VALUES = windowCardTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(windowCardTypeArr);
    }

    public static WindowCardType valueOf(String str) {
        return (WindowCardType) Enum.valueOf(WindowCardType.class, str);
    }

    public WindowCardType(String str, int i, long j) {
        this.type = j;
    }
}
