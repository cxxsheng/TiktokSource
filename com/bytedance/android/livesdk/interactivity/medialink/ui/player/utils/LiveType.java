package com.bytedance.android.livesdk.interactivity.medialink.ui.player.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LiveType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveType[] $VALUES;
    public static final LiveType OTHERS;
    public static final LiveType PC_LIVE;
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
        LiveType[] liveTypeArr = {liveType, liveType2, liveType3};
        $VALUES = liveTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveTypeArr);
    }

    public static LiveType valueOf(String str) {
        return (LiveType) Enum.valueOf(LiveType.class, str);
    }

    public LiveType(String str, int i) {
    }
}
