package com.bytedance.android.live.impl.utils.json;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class JsonItemType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ JsonItemType[] $VALUES;
    public static final JsonItemType DEFINITION_ITEM;
    public static final JsonItemType ENTER_ROOM_DURATION_ITEM;
    public static final JsonItemType FIRST_FRAME_LOAD_DURATION_ITEM;
    public static final JsonItemType FIRST_ROOM_PERFORMANCE_DATA_ITEM;
    public static final JsonItemType GIFT_SHOW_DATE_ITEM;
    public static final JsonItemType MINI_WINDOW_LOAD_DURATION_ITEM;
    public static final JsonItemType MINI_WINDOW_SHOW_DURATION_ITEM;
    public static final JsonItemType PREVIEW_CLICK_PV_ITEM;
    public static final JsonItemType PREVIEW_SHOW_PV_ITEM;
    public static final JsonItemType RESTART_LIVE_ALERT_SHOW_REASON_3_COUNT_ITEM;
    public static final JsonItemType STALL_ITEM;
    public static final JsonItemType STALL_LIVE_SENSITIVITY;
    public static final JsonItemType STALL_ROOM_SENSITIVITY;
    public static final JsonItemType START_LIVE_COUNT_ITEM;
    public static final JsonItemType WATCH_HOTROOM_PV_ITEM;
    public static final JsonItemType WATCH_LIVE_DATE_ITEM;
    public static final JsonItemType WATCH_ROOM_PV_ITEM;

    public static EnumEntries<JsonItemType> getEntries() {
        return $ENTRIES;
    }

    public static JsonItemType[] values() {
        return (JsonItemType[]) $VALUES.clone();
    }

    static {
        JsonItemType jsonItemType = new JsonItemType("STALL_ITEM", 0);
        STALL_ITEM = jsonItemType;
        JsonItemType jsonItemType2 = new JsonItemType("ENTER_ROOM_DURATION_ITEM", 1);
        ENTER_ROOM_DURATION_ITEM = jsonItemType2;
        JsonItemType jsonItemType3 = new JsonItemType("WATCH_ROOM_PV_ITEM", 2);
        WATCH_ROOM_PV_ITEM = jsonItemType3;
        JsonItemType jsonItemType4 = new JsonItemType("WATCH_HOTROOM_PV_ITEM", 3);
        WATCH_HOTROOM_PV_ITEM = jsonItemType4;
        JsonItemType jsonItemType5 = new JsonItemType("STALL_ROOM_SENSITIVITY", 4);
        STALL_ROOM_SENSITIVITY = jsonItemType5;
        JsonItemType jsonItemType6 = new JsonItemType("STALL_LIVE_SENSITIVITY", 5);
        STALL_LIVE_SENSITIVITY = jsonItemType6;
        JsonItemType jsonItemType7 = new JsonItemType("PREVIEW_SHOW_PV_ITEM", 6);
        PREVIEW_SHOW_PV_ITEM = jsonItemType7;
        JsonItemType jsonItemType8 = new JsonItemType("PREVIEW_CLICK_PV_ITEM", 7);
        PREVIEW_CLICK_PV_ITEM = jsonItemType8;
        JsonItemType jsonItemType9 = new JsonItemType("DEFINITION_ITEM", 8);
        DEFINITION_ITEM = jsonItemType9;
        JsonItemType jsonItemType10 = new JsonItemType("WATCH_LIVE_DATE_ITEM", 9);
        WATCH_LIVE_DATE_ITEM = jsonItemType10;
        JsonItemType jsonItemType11 = new JsonItemType("GIFT_SHOW_DATE_ITEM", 10);
        GIFT_SHOW_DATE_ITEM = jsonItemType11;
        JsonItemType jsonItemType12 = new JsonItemType("FIRST_FRAME_LOAD_DURATION_ITEM", 11);
        FIRST_FRAME_LOAD_DURATION_ITEM = jsonItemType12;
        JsonItemType jsonItemType13 = new JsonItemType("MINI_WINDOW_LOAD_DURATION_ITEM", 12);
        MINI_WINDOW_LOAD_DURATION_ITEM = jsonItemType13;
        JsonItemType jsonItemType14 = new JsonItemType("MINI_WINDOW_SHOW_DURATION_ITEM", 13);
        MINI_WINDOW_SHOW_DURATION_ITEM = jsonItemType14;
        JsonItemType jsonItemType15 = new JsonItemType("FIRST_ROOM_PERFORMANCE_DATA_ITEM", 14);
        FIRST_ROOM_PERFORMANCE_DATA_ITEM = jsonItemType15;
        JsonItemType jsonItemType16 = new JsonItemType("START_LIVE_COUNT_ITEM", 15);
        START_LIVE_COUNT_ITEM = jsonItemType16;
        JsonItemType jsonItemType17 = new JsonItemType("RESTART_LIVE_ALERT_SHOW_REASON_3_COUNT_ITEM", 16);
        RESTART_LIVE_ALERT_SHOW_REASON_3_COUNT_ITEM = jsonItemType17;
        JsonItemType[] jsonItemTypeArr = {jsonItemType, jsonItemType2, jsonItemType3, jsonItemType4, jsonItemType5, jsonItemType6, jsonItemType7, jsonItemType8, jsonItemType9, jsonItemType10, jsonItemType11, jsonItemType12, jsonItemType13, jsonItemType14, jsonItemType15, jsonItemType16, jsonItemType17};
        $VALUES = jsonItemTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(jsonItemTypeArr);
    }

    public static JsonItemType valueOf(String str) {
        return (JsonItemType) Enum.valueOf(JsonItemType.class, str);
    }

    public JsonItemType(String str, int i) {
    }
}
