package com.bytedance.android.live.profile.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class EventType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EventType[] $VALUES;
    public static final EventType CallDismiss;
    public static final EventType ClickBackCode;
    public static final EventType ClickOutside;
    public static final EventType EnterAnimTimeout;
    public static final EventType ProfileUserInRespIsNull;
    public static final EventType RoomUserInRespIsNull;
    public final String description;
    public final String key;

    public static EnumEntries<EventType> getEntries() {
        return $ENTRIES;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getKey() {
        return this.key;
    }

    public static EventType[] values() {
        return (EventType[]) $VALUES.clone();
    }

    static {
        EventType eventType = new EventType("EnterAnimTimeout", 0, "event_enter_anim_timeout", "进场动画等待超时");
        EnterAnimTimeout = eventType;
        EventType eventType2 = new EventType("ClickOutside", 1, "event_click_out_side", "用户点击外部蒙层");
        ClickOutside = eventType2;
        EventType eventType3 = new EventType("ClickBackCode", 2, "event_click_back_code", "点击返回键");
        ClickBackCode = eventType3;
        EventType eventType4 = new EventType("CallDismiss", 3, "event_call_dismiss", "调用了dismiss方法");
        CallDismiss = eventType4;
        EventType eventType5 = new EventType("RoomUserInRespIsNull", 4, "event_room_user_is_null", "响应中的room_user为null");
        RoomUserInRespIsNull = eventType5;
        EventType eventType6 = new EventType("ProfileUserInRespIsNull", 5, "event_profile_user_is_null", "响应中的profile_user为null");
        ProfileUserInRespIsNull = eventType6;
        EventType[] eventTypeArr = {eventType, eventType2, eventType3, eventType4, eventType5, eventType6};
        $VALUES = eventTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(eventTypeArr);
    }

    public static EventType valueOf(String str) {
        return (EventType) Enum.valueOf(EventType.class, str);
    }

    public EventType(String str, int i, String str2, String str3) {
        this.key = str2;
        this.description = str3;
    }
}
