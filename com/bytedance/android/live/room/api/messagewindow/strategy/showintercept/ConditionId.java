package com.bytedance.android.live.room.api.messagewindow.strategy.showintercept;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class ConditionId {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ConditionId[] $VALUES;
    public static final ConditionId ALREADY_FOLLOWED_NOT_DISPLAY;
    public static final ConditionId ANCHOR_EXIT_MIC_NOT_DISPLAY;
    public static final ConditionId CARD_SHOW_INTERVAL_TIME_LIMIT;
    public static final ConditionId EXIT_CARD_TIMES_LIMIT;
    public static final ConditionId PRELOADING_RESULT_LIMIT;
    public static final ConditionId SAME_ANCHOR_NOT_DISPLAY;
    public static final ConditionId SCREEN_ORIENTATION_LIMIT;
    public final String desc;
    public final int value;

    public static EnumEntries<ConditionId> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final int getValue() {
        return this.value;
    }

    public static ConditionId[] values() {
        return (ConditionId[]) $VALUES.clone();
    }

    static {
        ConditionId conditionId = new ConditionId("CARD_SHOW_INTERVAL_TIME_LIMIT", 0, 1, "相同类型卡片展示间隔Ns");
        CARD_SHOW_INTERVAL_TIME_LIMIT = conditionId;
        ConditionId conditionId2 = new ConditionId("EXIT_CARD_TIMES_LIMIT", 1, 2, "卡片被关闭N次后不再触发展示");
        EXIT_CARD_TIMES_LIMIT = conditionId2;
        ConditionId conditionId3 = new ConditionId("ALREADY_FOLLOWED_NOT_DISPLAY", 2, 1001, "观众已关注的主播不展示");
        ALREADY_FOLLOWED_NOT_DISPLAY = conditionId3;
        ConditionId conditionId4 = new ConditionId("SAME_ANCHOR_NOT_DISPLAY", 3, 1002, "同一个主播直播间（上麦期间）仅展示一次卡片");
        SAME_ANCHOR_NOT_DISPLAY = conditionId4;
        ConditionId conditionId5 = new ConditionId("ANCHOR_EXIT_MIC_NOT_DISPLAY", 4, 1003, "主播关注卡片仅出在主播自己直播间内：下麦后不再触发");
        ANCHOR_EXIT_MIC_NOT_DISPLAY = conditionId5;
        ConditionId conditionId6 = new ConditionId("PRELOADING_RESULT_LIMIT", 5, 9998, "预加载状态限制，需等待预加载状态完成才能展示");
        PRELOADING_RESULT_LIMIT = conditionId6;
        ConditionId conditionId7 = new ConditionId("SCREEN_ORIENTATION_LIMIT", 6, 9999, "屏幕状态限制");
        SCREEN_ORIENTATION_LIMIT = conditionId7;
        ConditionId[] conditionIdArr = {conditionId, conditionId2, conditionId3, conditionId4, conditionId5, conditionId6, conditionId7};
        $VALUES = conditionIdArr;
        $ENTRIES = EnumEntriesKt.enumEntries(conditionIdArr);
    }

    public static ConditionId valueOf(String str) {
        return (ConditionId) Enum.valueOf(ConditionId.class, str);
    }

    public ConditionId(String str, int i, int i2, String str2) {
        this.value = i2;
        this.desc = str2;
    }
}
