package com.bytedance.android.live.room.api.messagewindow.container;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class MsgWindowPosition {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MsgWindowPosition[] $VALUES;
    public static final MsgWindowPosition BOTTOM_RIGHT;
    public static final MsgWindowPosition TOP_LEFT;
    public static final MsgWindowPosition TOP_RIGHT;

    public static EnumEntries<MsgWindowPosition> getEntries() {
        return $ENTRIES;
    }

    public static MsgWindowPosition[] values() {
        return (MsgWindowPosition[]) $VALUES.clone();
    }

    static {
        MsgWindowPosition msgWindowPosition = new MsgWindowPosition("BOTTOM_RIGHT", 0);
        BOTTOM_RIGHT = msgWindowPosition;
        MsgWindowPosition msgWindowPosition2 = new MsgWindowPosition("TOP_LEFT", 1);
        TOP_LEFT = msgWindowPosition2;
        MsgWindowPosition msgWindowPosition3 = new MsgWindowPosition("TOP_RIGHT", 2);
        TOP_RIGHT = msgWindowPosition3;
        MsgWindowPosition[] msgWindowPositionArr = {msgWindowPosition, msgWindowPosition2, msgWindowPosition3};
        $VALUES = msgWindowPositionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(msgWindowPositionArr);
    }

    public static MsgWindowPosition valueOf(String str) {
        return (MsgWindowPosition) Enum.valueOf(MsgWindowPosition.class, str);
    }

    public MsgWindowPosition(String str, int i) {
    }
}
