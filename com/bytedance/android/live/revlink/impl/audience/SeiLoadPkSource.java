package com.bytedance.android.live.revlink.impl.audience;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SeiLoadPkSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SeiLoadPkSource[] $VALUES;
    public static final SeiLoadPkSource ENTER_ROOM;
    public static final SeiLoadPkSource NORMAL_SEI;
    public static final SeiLoadPkSource UNLOAD_LINK;

    public static EnumEntries<SeiLoadPkSource> getEntries() {
        return $ENTRIES;
    }

    public static SeiLoadPkSource[] values() {
        return (SeiLoadPkSource[]) $VALUES.clone();
    }

    static {
        SeiLoadPkSource seiLoadPkSource = new SeiLoadPkSource("NORMAL_SEI", 0);
        NORMAL_SEI = seiLoadPkSource;
        SeiLoadPkSource seiLoadPkSource2 = new SeiLoadPkSource("ENTER_ROOM", 1);
        ENTER_ROOM = seiLoadPkSource2;
        SeiLoadPkSource seiLoadPkSource3 = new SeiLoadPkSource("UNLOAD_LINK", 2);
        UNLOAD_LINK = seiLoadPkSource3;
        SeiLoadPkSource[] seiLoadPkSourceArr = {seiLoadPkSource, seiLoadPkSource2, seiLoadPkSource3};
        $VALUES = seiLoadPkSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(seiLoadPkSourceArr);
    }

    public static SeiLoadPkSource valueOf(String str) {
        return (SeiLoadPkSource) Enum.valueOf(SeiLoadPkSource.class, str);
    }

    public SeiLoadPkSource(String str, int i) {
    }
}
