package android.ss.com.vboost;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes.dex */
public enum EventType {
    EVENT_TEMP("event_temp", 0),
    EVENT_NET("event_net", 1);

    public int index;
    public String name;

    EventType(EventType eventType) {
        this.name = eventType.name;
        this.index = eventType.index;
    }

    EventType(String str, int i) {
        this.name = str;
        this.index = i;
    }

    public static EventType valueOf(int i) {
        for (EventType eventType : values()) {
            if (i == eventType.index) {
                return eventType;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Can't find enum type for index: ");
        sb.append(i);
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    public int getIndex() {
        return this.index;
    }

    public String getName() {
        return this.name;
    }
}
