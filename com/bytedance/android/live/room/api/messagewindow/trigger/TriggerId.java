package com.bytedance.android.live.room.api.messagewindow.trigger;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class TriggerId {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TriggerId[] $VALUES;
    public static final TriggerId CYCLE_DISPLAY_WITH_LIMITED_TIMES_TRIGGER;
    public static final TriggerId ENTER_ROOM_TIME_LIMIT;
    public static final TriggerId EXIT_MIC_TIME_LIMIT;
    public static final TriggerId NO_LIMIT_TRIGGER;
    public final String desc;
    public final int value;

    public static EnumEntries<TriggerId> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final int getValue() {
        return this.value;
    }

    public static TriggerId[] values() {
        return (TriggerId[]) $VALUES.clone();
    }

    static {
        TriggerId triggerId = new TriggerId("NO_LIMIT_TRIGGER", 0, -1, "无需被动触发");
        NO_LIMIT_TRIGGER = triggerId;
        TriggerId triggerId2 = new TriggerId("ENTER_ROOM_TIME_LIMIT", 1, 1, "进房Ns后触发");
        ENTER_ROOM_TIME_LIMIT = triggerId2;
        TriggerId triggerId3 = new TriggerId("CYCLE_DISPLAY_WITH_LIMITED_TIMES_TRIGGER", 2, 2, "循环展示");
        CYCLE_DISPLAY_WITH_LIMITED_TIMES_TRIGGER = triggerId3;
        TriggerId triggerId4 = new TriggerId("EXIT_MIC_TIME_LIMIT", 3, 1001, "上麦主播下麦前Ns");
        EXIT_MIC_TIME_LIMIT = triggerId4;
        TriggerId[] triggerIdArr = {triggerId, triggerId2, triggerId3, triggerId4};
        $VALUES = triggerIdArr;
        $ENTRIES = EnumEntriesKt.enumEntries(triggerIdArr);
    }

    public static TriggerId valueOf(String str) {
        return (TriggerId) Enum.valueOf(TriggerId.class, str);
    }

    public TriggerId(String str, int i, int i2, String str2) {
        this.value = i2;
        this.desc = str2;
    }
}
