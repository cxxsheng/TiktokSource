package com.bytedance.android.live.revlink.impl.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class PKLoadSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PKLoadSource[] $VALUES;
    public static final PKLoadSource LinkerEnter;
    public static final PKLoadSource RoomEnter;
    public static final PKLoadSource SeiBackUp;
    public static final PKLoadSource UnKnown;

    public static EnumEntries<PKLoadSource> getEntries() {
        return $ENTRIES;
    }

    public static PKLoadSource[] values() {
        return (PKLoadSource[]) $VALUES.clone();
    }

    static {
        PKLoadSource pKLoadSource = new PKLoadSource("UnKnown", 0);
        UnKnown = pKLoadSource;
        PKLoadSource pKLoadSource2 = new PKLoadSource("RoomEnter", 1);
        RoomEnter = pKLoadSource2;
        PKLoadSource pKLoadSource3 = new PKLoadSource("LinkerEnter", 2);
        LinkerEnter = pKLoadSource3;
        PKLoadSource pKLoadSource4 = new PKLoadSource("SeiBackUp", 3);
        SeiBackUp = pKLoadSource4;
        PKLoadSource[] pKLoadSourceArr = {pKLoadSource, pKLoadSource2, pKLoadSource3, pKLoadSource4};
        $VALUES = pKLoadSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pKLoadSourceArr);
    }

    public static PKLoadSource valueOf(String str) {
        return (PKLoadSource) Enum.valueOf(PKLoadSource.class, str);
    }

    public PKLoadSource(String str, int i) {
    }
}
