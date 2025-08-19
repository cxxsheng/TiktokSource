package com.bytedance.android.livesdk.interactivity.publicscreen.repository;

import X.C1589590rMI;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.ss.ugc.live.sdk.message.data.IMessage;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes27.dex */
public interface IPSMessageRepoManager {
    void bb1(List<? extends IMessage> list);

    void fk(C1589590rMI c1589590rMI);

    void i61(String str);

    void xh0(C1589590rMI c1589590rMI);

    void yn0(IBaseLiveMessage iBaseLiveMessage);

    public interface Listener {
        void LIZ(List<? extends IMessage> list);

        void onFirstMessage(List<? extends IMessage> list, boolean z);

        void onMessage(IMessage iMessage);

        void onRepoEvent(Event event);

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* loaded from: classes13.dex */
        public static final class Event {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ Event[] $VALUES;
            public static final Event PAUSE;
            public static final Event RESUME;
            public static final Event UPDATE;

            public static EnumEntries<Event> getEntries() {
                return $ENTRIES;
            }

            public static Event[] values() {
                return (Event[]) $VALUES.clone();
            }

            static {
                Event event = new Event("PAUSE", 0);
                PAUSE = event;
                Event event2 = new Event("RESUME", 1);
                RESUME = event2;
                Event event3 = new Event("UPDATE", 2);
                UPDATE = event3;
                Event[] eventArr = {event, event2, event3};
                $VALUES = eventArr;
                $ENTRIES = EnumEntriesKt.enumEntries(eventArr);
            }

            public static Event valueOf(String str) {
                return (Event) Enum.valueOf(Event.class, str);
            }

            public Event(String str, int i) {
            }
        }
    }
}
