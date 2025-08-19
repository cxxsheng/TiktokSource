package com.bytedance.android.live.broadcastgame.xplay.singlecast;

import com.bytedance.android.live.broadcastgame.xplay.singlecast.XplayGameCastService;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes25.dex */
public interface IXplayGameCastService {
    XplayGameCastService.GameCastSessionImpl LIZ(Pair pair);

    public interface IGameCastSession {
        void stop();

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class Event {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ Event[] $VALUES;
            public static final Event CastMinimized;
            public static final Event CastResumed;
            public static final Event CastStarted;
            public static final Event CastStopped;
            public static final Event ResumeCastClicked;

            public static EnumEntries<Event> getEntries() {
                return $ENTRIES;
            }

            public static Event[] values() {
                return (Event[]) $VALUES.clone();
            }

            static {
                Event event = new Event("CastStarted", 0);
                CastStarted = event;
                Event event2 = new Event("CastStopped", 1);
                CastStopped = event2;
                Event event3 = new Event("CastMinimized", 2);
                CastMinimized = event3;
                Event event4 = new Event("CastResumed", 3);
                CastResumed = event4;
                Event event5 = new Event("ResumeCastClicked", 4);
                ResumeCastClicked = event5;
                Event[] eventArr = {event, event2, event3, event4, event5};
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
