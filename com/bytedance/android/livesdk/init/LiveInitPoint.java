package com.bytedance.android.livesdk.init;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class LiveInitPoint {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveInitPoint[] $VALUES;
    public static final LiveInitPoint COMPLETE_AFTER;
    public static final LiveInitPoint COMPLETE_INIT;
    public static final LiveInitPoint ENTER_ROOM;
    public static final LiveInitPoint LAZY;
    public static final LiveInitPoint PRE_INIT;

    public static EnumEntries<LiveInitPoint> getEntries() {
        return $ENTRIES;
    }

    public static LiveInitPoint[] values() {
        return (LiveInitPoint[]) $VALUES.clone();
    }

    static {
        LiveInitPoint liveInitPoint = new LiveInitPoint("PRE_INIT", 0);
        PRE_INIT = liveInitPoint;
        LiveInitPoint liveInitPoint2 = new LiveInitPoint("COMPLETE_INIT", 1);
        COMPLETE_INIT = liveInitPoint2;
        LiveInitPoint liveInitPoint3 = new LiveInitPoint("COMPLETE_AFTER", 2);
        COMPLETE_AFTER = liveInitPoint3;
        LiveInitPoint liveInitPoint4 = new LiveInitPoint("ENTER_ROOM", 3);
        ENTER_ROOM = liveInitPoint4;
        LiveInitPoint liveInitPoint5 = new LiveInitPoint("LAZY", 4);
        LAZY = liveInitPoint5;
        LiveInitPoint[] liveInitPointArr = {liveInitPoint, liveInitPoint2, liveInitPoint3, liveInitPoint4, liveInitPoint5};
        $VALUES = liveInitPointArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveInitPointArr);
    }

    public static LiveInitPoint valueOf(String str) {
        return (LiveInitPoint) Enum.valueOf(LiveInitPoint.class, str);
    }

    public LiveInitPoint(String str, int i) {
    }
}
