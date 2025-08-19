package com.bytedance.android.live.broadcast.preview.inter;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class BroadcastStreamDestroyReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BroadcastStreamDestroyReason[] $VALUES;
    public static final BroadcastStreamDestroyReason CAMERA_PAGE;
    public static final BroadcastStreamDestroyReason EXIT_PREVIEW_PAGE;
    public static final BroadcastStreamDestroyReason EXIT_ROOM;
    public static final BroadcastStreamDestroyReason NEED_RESTART_IN_PREVIEW;
    public static final BroadcastStreamDestroyReason NEED_RESTART_IN_ROOM;

    public static EnumEntries<BroadcastStreamDestroyReason> getEntries() {
        return $ENTRIES;
    }

    public static BroadcastStreamDestroyReason[] values() {
        return (BroadcastStreamDestroyReason[]) $VALUES.clone();
    }

    static {
        BroadcastStreamDestroyReason broadcastStreamDestroyReason = new BroadcastStreamDestroyReason("CAMERA_PAGE", 0);
        CAMERA_PAGE = broadcastStreamDestroyReason;
        BroadcastStreamDestroyReason broadcastStreamDestroyReason2 = new BroadcastStreamDestroyReason("NEED_RESTART_IN_ROOM", 1);
        NEED_RESTART_IN_ROOM = broadcastStreamDestroyReason2;
        BroadcastStreamDestroyReason broadcastStreamDestroyReason3 = new BroadcastStreamDestroyReason("NEED_RESTART_IN_PREVIEW", 2);
        NEED_RESTART_IN_PREVIEW = broadcastStreamDestroyReason3;
        BroadcastStreamDestroyReason broadcastStreamDestroyReason4 = new BroadcastStreamDestroyReason("EXIT_PREVIEW_PAGE", 3);
        EXIT_PREVIEW_PAGE = broadcastStreamDestroyReason4;
        BroadcastStreamDestroyReason broadcastStreamDestroyReason5 = new BroadcastStreamDestroyReason("EXIT_ROOM", 4);
        EXIT_ROOM = broadcastStreamDestroyReason5;
        BroadcastStreamDestroyReason[] broadcastStreamDestroyReasonArr = {broadcastStreamDestroyReason, broadcastStreamDestroyReason2, broadcastStreamDestroyReason3, broadcastStreamDestroyReason4, broadcastStreamDestroyReason5};
        $VALUES = broadcastStreamDestroyReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(broadcastStreamDestroyReasonArr);
    }

    public static BroadcastStreamDestroyReason valueOf(String str) {
        return (BroadcastStreamDestroyReason) Enum.valueOf(BroadcastStreamDestroyReason.class, str);
    }

    public BroadcastStreamDestroyReason(String str, int i) {
    }
}
