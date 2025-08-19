package com.bytedance.android.ec.store.common.p005const;

import java.io.Serializable;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class LiveStyles implements Serializable {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveStyles[] $VALUES;
    public static final LiveStyles FLOATWINDOW;
    public static final LiveStyles HEADERLIVE;
    public static final LiveStyles NOLIVE;
    public static final LiveStyles UNDEFINED;
    public final int type;

    public static EnumEntries<LiveStyles> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static LiveStyles[] values() {
        return (LiveStyles[]) $VALUES.clone();
    }

    static {
        LiveStyles liveStyles = new LiveStyles("UNDEFINED", 0, -1);
        UNDEFINED = liveStyles;
        LiveStyles liveStyles2 = new LiveStyles("HEADERLIVE", 1, 0);
        HEADERLIVE = liveStyles2;
        LiveStyles liveStyles3 = new LiveStyles("FLOATWINDOW", 2, 1);
        FLOATWINDOW = liveStyles3;
        LiveStyles liveStyles4 = new LiveStyles("NOLIVE", 3, 2);
        NOLIVE = liveStyles4;
        LiveStyles[] liveStylesArr = {liveStyles, liveStyles2, liveStyles3, liveStyles4};
        $VALUES = liveStylesArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveStylesArr);
    }

    public static LiveStyles valueOf(String str) {
        return (LiveStyles) Enum.valueOf(LiveStyles.class, str);
    }

    public LiveStyles(String str, int i, int i2) {
        this.type = i2;
    }
}
