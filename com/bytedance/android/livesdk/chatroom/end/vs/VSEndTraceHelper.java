package com.bytedance.android.livesdk.chatroom.end.vs;

import X.C914880Zo3;
import X.C929660aBt;
import X.C929670aBu;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class VSEndTraceHelper {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class EventType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ EventType[] $VALUES;
        public static final EventType CREATE_CONTAINER_ERROR;
        public static final EventType FINISH_URL_EMPTY;
        public static final EventType LOAD_URL_ERROR;
        public final int code;
        public final String event;

        public static EnumEntries<EventType> getEntries() {
            return $ENTRIES;
        }

        public final int getCode() {
            return this.code;
        }

        public final String getEvent() {
            return this.event;
        }

        public static EventType[] values() {
            return (EventType[]) $VALUES.clone();
        }

        static {
            EventType eventType = new EventType("FINISH_URL_EMPTY", 0, "finish_url_empty", 1);
            FINISH_URL_EMPTY = eventType;
            EventType eventType2 = new EventType("CREATE_CONTAINER_ERROR", 1, "create_container_error", 2);
            CREATE_CONTAINER_ERROR = eventType2;
            EventType eventType3 = new EventType("LOAD_URL_ERROR", 2, "load_url_error", 3);
            LOAD_URL_ERROR = eventType3;
            EventType[] eventTypeArr = {eventType, eventType2, eventType3};
            $VALUES = eventTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(eventTypeArr);
        }

        public static EventType valueOf(String str) {
            return (EventType) Enum.valueOf(EventType.class, str);
        }

        public EventType(String str, int i, String str2, int i2) {
            this.event = str2;
            this.code = i2;
        }
    }

    public static void LIZ(EventType eventType, String errMsg, long j, String anchorId, String userId) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(userId, "userId");
        C929660aBt c929660aBtLIZ = C929670aBu.LIZ(eventType.getEvent(), "vs_end_page_trace");
        c929660aBtLIZ.LJ = "webcast_client_show";
        c929660aBtLIZ.LJI = String.valueOf(j);
        c929660aBtLIZ.LJII = anchorId;
        userId.toString();
        c929660aBtLIZ.LJIIIIZZ = userId;
        c929660aBtLIZ.LJIIIZ = Integer.valueOf(eventType.getCode());
        c929660aBtLIZ.LJIIJ = errMsg;
        c929660aBtLIZ.LIZIZ("false", "is_fe");
        C914880Zo3.LIZIZ(c929660aBtLIZ.LIZ(), null);
    }
}
