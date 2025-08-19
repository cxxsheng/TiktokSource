package com.bytedance.android.live.revenue.platform.container.impl.core;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class NotifyRoomStateRequestState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NotifyRoomStateRequestState[] $VALUES;
    public static final NotifyRoomStateRequestState COMPONENTS_LOADED;
    public static final NotifyRoomStateRequestState ENTERED;
    public static final NotifyRoomStateRequestState LEFT;
    public static final NotifyRoomStateRequestState PRE_ENTERED;
    public static final NotifyRoomStateRequestState UNKNOWN;
    public final int tag;

    public static EnumEntries<NotifyRoomStateRequestState> getEntries() {
        return $ENTRIES;
    }

    public final int getTag() {
        return this.tag;
    }

    public static NotifyRoomStateRequestState[] values() {
        return (NotifyRoomStateRequestState[]) $VALUES.clone();
    }

    static {
        NotifyRoomStateRequestState notifyRoomStateRequestState = new NotifyRoomStateRequestState("UNKNOWN", 0, 0);
        UNKNOWN = notifyRoomStateRequestState;
        NotifyRoomStateRequestState notifyRoomStateRequestState2 = new NotifyRoomStateRequestState("ENTERED", 1, 1);
        ENTERED = notifyRoomStateRequestState2;
        NotifyRoomStateRequestState notifyRoomStateRequestState3 = new NotifyRoomStateRequestState("COMPONENTS_LOADED", 2, 3);
        COMPONENTS_LOADED = notifyRoomStateRequestState3;
        NotifyRoomStateRequestState notifyRoomStateRequestState4 = new NotifyRoomStateRequestState("PRE_ENTERED", 3, 4);
        PRE_ENTERED = notifyRoomStateRequestState4;
        NotifyRoomStateRequestState notifyRoomStateRequestState5 = new NotifyRoomStateRequestState("LEFT", 4, 20);
        LEFT = notifyRoomStateRequestState5;
        NotifyRoomStateRequestState[] notifyRoomStateRequestStateArr = {notifyRoomStateRequestState, notifyRoomStateRequestState2, notifyRoomStateRequestState3, notifyRoomStateRequestState4, notifyRoomStateRequestState5};
        $VALUES = notifyRoomStateRequestStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(notifyRoomStateRequestStateArr);
    }

    public static NotifyRoomStateRequestState valueOf(String str) {
        return (NotifyRoomStateRequestState) Enum.valueOf(NotifyRoomStateRequestState.class, str);
    }

    public NotifyRoomStateRequestState(String str, int i, int i2) {
        this.tag = i2;
    }
}
