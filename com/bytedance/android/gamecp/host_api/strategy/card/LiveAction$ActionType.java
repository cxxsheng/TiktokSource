package com.bytedance.android.gamecp.host_api.strategy.card;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class LiveAction$ActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveAction$ActionType[] $VALUES;
    public static final LiveAction$ActionType ACTION_MUTE;
    public final int type = 5;

    public static EnumEntries<LiveAction$ActionType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static LiveAction$ActionType[] values() {
        return (LiveAction$ActionType[]) $VALUES.clone();
    }

    static {
        LiveAction$ActionType liveAction$ActionType = new LiveAction$ActionType();
        ACTION_MUTE = liveAction$ActionType;
        LiveAction$ActionType[] liveAction$ActionTypeArr = {liveAction$ActionType};
        $VALUES = liveAction$ActionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveAction$ActionTypeArr);
    }

    public static LiveAction$ActionType valueOf(String str) {
        return (LiveAction$ActionType) Enum.valueOf(LiveAction$ActionType.class, str);
    }
}
