package com.bytedance.android.live.revlink.impl.multianchor.player.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class LiveType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveType[] $VALUES;
    public static final LiveType AUDIO;
    public static final LiveType OTHERS;
    public static final LiveType PC_LIVE;
    public static final LiveType SCREEN_RECORD;
    public static final LiveType VIDEO;

    public static EnumEntries<LiveType> getEntries() {
        return $ENTRIES;
    }

    public static LiveType[] values() {
        return (LiveType[]) $VALUES.clone();
    }

    static {
        LiveType liveType = new LiveType("PC_LIVE", 0);
        PC_LIVE = liveType;
        LiveType liveType2 = new LiveType("VIDEO", 1);
        VIDEO = liveType2;
        LiveType liveType3 = new LiveType("OTHERS", 2);
        OTHERS = liveType3;
        LiveType liveType4 = new LiveType("AUDIO", 3);
        AUDIO = liveType4;
        LiveType liveType5 = new LiveType("SCREEN_RECORD", 4);
        SCREEN_RECORD = liveType5;
        LiveType[] liveTypeArr = {liveType, liveType2, liveType3, liveType4, liveType5};
        $VALUES = liveTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveTypeArr);
    }

    public static LiveType valueOf(String str) {
        return (LiveType) Enum.valueOf(LiveType.class, str);
    }

    public LiveType(String str, int i) {
    }
}
