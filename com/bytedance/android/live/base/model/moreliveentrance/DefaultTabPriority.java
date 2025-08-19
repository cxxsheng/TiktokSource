package com.bytedance.android.live.base.model.moreliveentrance;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class DefaultTabPriority {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DefaultTabPriority[] $VALUES;
    public static final DefaultTabPriority DEFAULT;
    public static final DefaultTabPriority MORE_LIVE;
    public static final DefaultTabPriority RED_POINT;
    public final int value;

    public static EnumEntries<DefaultTabPriority> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static DefaultTabPriority[] values() {
        return (DefaultTabPriority[]) $VALUES.clone();
    }

    static {
        DefaultTabPriority defaultTabPriority = new DefaultTabPriority("DEFAULT", 0, 0);
        DEFAULT = defaultTabPriority;
        DefaultTabPriority defaultTabPriority2 = new DefaultTabPriority("RED_POINT", 1, 1);
        RED_POINT = defaultTabPriority2;
        DefaultTabPriority defaultTabPriority3 = new DefaultTabPriority("MORE_LIVE", 2, 2);
        MORE_LIVE = defaultTabPriority3;
        DefaultTabPriority[] defaultTabPriorityArr = {defaultTabPriority, defaultTabPriority2, defaultTabPriority3};
        $VALUES = defaultTabPriorityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(defaultTabPriorityArr);
    }

    public static DefaultTabPriority valueOf(String str) {
        return (DefaultTabPriority) Enum.valueOf(DefaultTabPriority.class, str);
    }

    public DefaultTabPriority(String str, int i, int i2) {
        this.value = i2;
    }
}
