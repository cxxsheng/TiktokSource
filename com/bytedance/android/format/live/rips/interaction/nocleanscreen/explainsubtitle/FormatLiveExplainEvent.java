package com.bytedance.android.format.live.rips.interaction.nocleanscreen.explainsubtitle;

import com.bytedance.android.format.live.message.LiveVideoSEIMsgLiveContent;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class FormatLiveExplainEvent {
    public boolean LIZJ;
    public boolean LIZLLL;
    public EventType LIZ = EventType.UNKNOWN;
    public String LIZIZ = "";
    public String LJ = "";
    public String LJFF = "";
    public int LJI = LiveVideoSEIMsgLiveContent.LiveContentTriggerType.LiveContentTriggerType_Invalid.getMode();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class EventType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ EventType[] $VALUES;
        public static final EventType END;
        public static final EventType START;
        public static final EventType UNKNOWN;

        public static EnumEntries<EventType> getEntries() {
            return $ENTRIES;
        }

        public static EventType[] values() {
            return (EventType[]) $VALUES.clone();
        }

        static {
            EventType eventType = new EventType("UNKNOWN", 0);
            UNKNOWN = eventType;
            EventType eventType2 = new EventType("START", 1);
            START = eventType2;
            EventType eventType3 = new EventType("END", 2);
            END = eventType3;
            EventType[] eventTypeArr = {eventType, eventType2, eventType3};
            $VALUES = eventTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(eventTypeArr);
        }

        public static EventType valueOf(String str) {
            return (EventType) Enum.valueOf(EventType.class, str);
        }

        public EventType(String str, int i) {
        }
    }

    public final void LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJ = str;
    }

    public final void LIZIZ(EventType eventType) {
        Intrinsics.checkNotNullParameter(eventType, "<set-?>");
        this.LIZ = eventType;
    }
}
