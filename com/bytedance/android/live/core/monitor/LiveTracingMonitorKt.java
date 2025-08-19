package com.bytedance.android.live.core.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes52.dex */
public final class LiveTracingMonitorKt {
    public static final LiveTracingMonitorKt LIZ = new LiveTracingMonitorKt();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes39.dex */
    public static final class EventModule {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ EventModule[] $VALUES;
        public static final EventModule MEDIA_MULTI_LINKER;
        public static final EventModule MULTI_LINKER;
        public static final EventModule PK;
        public static final EventModule SCREEN_LINKER;
        public final String typeName;

        public static EnumEntries<EventModule> getEntries() {
            return $ENTRIES;
        }

        public final String getTypeName() {
            return this.typeName;
        }

        public static EventModule[] values() {
            return (EventModule[]) $VALUES.clone();
        }

        static {
            EventModule eventModule = new EventModule("PK", 0, "pk");
            PK = eventModule;
            EventModule eventModule2 = new EventModule("MULTI_LINKER", 1, "muti_linker");
            MULTI_LINKER = eventModule2;
            EventModule eventModule3 = new EventModule("MEDIA_MULTI_LINKER", 2, "media_muti_linker");
            MEDIA_MULTI_LINKER = eventModule3;
            EventModule eventModule4 = new EventModule("SCREEN_LINKER", 3, "screen_linker");
            SCREEN_LINKER = eventModule4;
            EventModule[] eventModuleArr = {eventModule, eventModule2, eventModule3, eventModule4};
            $VALUES = eventModuleArr;
            $ENTRIES = EnumEntriesKt.enumEntries(eventModuleArr);
        }

        public static EventModule valueOf(String str) {
            return (EventModule) Enum.valueOf(EventModule.class, str);
        }

        public EventModule(String str, int i, String str2) {
            this.typeName = str2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class EventType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ EventType[] $VALUES;
        public static final EventType BUSSINESS_API_CALL;
        public static final EventType MESSAGE_RECEIVED;
        public static final EventType SDK_CALLBACK;
        public static final EventType SDK_INTERFACE_CALL;
        public static final EventType SERVER_API_CALL;
        public final String typeName;

        public static EnumEntries<EventType> getEntries() {
            return $ENTRIES;
        }

        public final String getTypeName() {
            return this.typeName;
        }

        public static EventType[] values() {
            return (EventType[]) $VALUES.clone();
        }

        static {
            EventType eventType = new EventType("BUSSINESS_API_CALL", 0, "bussiness_api_call");
            BUSSINESS_API_CALL = eventType;
            EventType eventType2 = new EventType("SERVER_API_CALL", 1, "server_api_call");
            SERVER_API_CALL = eventType2;
            EventType eventType3 = new EventType("MESSAGE_RECEIVED", 2, "message_received");
            MESSAGE_RECEIVED = eventType3;
            EventType eventType4 = new EventType("SDK_INTERFACE_CALL", 3, "sdk_interface_call");
            SDK_INTERFACE_CALL = eventType4;
            EventType eventType5 = new EventType("SDK_CALLBACK", 4, "sdk_callback");
            SDK_CALLBACK = eventType5;
            EventType[] eventTypeArr = {eventType, eventType2, eventType3, eventType4, eventType5};
            $VALUES = eventTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(eventTypeArr);
        }

        public static EventType valueOf(String str) {
            return (EventType) Enum.valueOf(EventType.class, str);
        }

        public EventType(String str, int i, String str2) {
            this.typeName = str2;
        }
    }

    public static EventModule LIZ(int i) {
        if (i != 1) {
            if (i != 14) {
                if (i != 17) {
                    return EventModule.MULTI_LINKER;
                }
                return EventModule.MEDIA_MULTI_LINKER;
            }
            return EventModule.SCREEN_LINKER;
        }
        return EventModule.PK;
    }
}
