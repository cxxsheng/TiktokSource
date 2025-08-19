package com.bytedance.android.live.room.api.messagewindow.process;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class MsgWindowAdjustSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MsgWindowAdjustSource[] $VALUES;
    public static final MsgWindowAdjustSource UNKNOWN;
    public static final MsgWindowAdjustSource VS_LANDSCAPE_MSG_BOARD;
    public final String description;

    public static EnumEntries<MsgWindowAdjustSource> getEntries() {
        return $ENTRIES;
    }

    public final String getDescription() {
        return this.description;
    }

    public static MsgWindowAdjustSource[] values() {
        return (MsgWindowAdjustSource[]) $VALUES.clone();
    }

    static {
        MsgWindowAdjustSource msgWindowAdjustSource = new MsgWindowAdjustSource("UNKNOWN", 0, "unknown");
        UNKNOWN = msgWindowAdjustSource;
        MsgWindowAdjustSource msgWindowAdjustSource2 = new MsgWindowAdjustSource("VS_LANDSCAPE_MSG_BOARD", 1, "vsLandscapeMessageBoard");
        VS_LANDSCAPE_MSG_BOARD = msgWindowAdjustSource2;
        MsgWindowAdjustSource[] msgWindowAdjustSourceArr = {msgWindowAdjustSource, msgWindowAdjustSource2};
        $VALUES = msgWindowAdjustSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(msgWindowAdjustSourceArr);
    }

    public static MsgWindowAdjustSource valueOf(String str) {
        return (MsgWindowAdjustSource) Enum.valueOf(MsgWindowAdjustSource.class, str);
    }

    public MsgWindowAdjustSource(String str, int i, String str2) {
        this.description = str2;
    }
}
