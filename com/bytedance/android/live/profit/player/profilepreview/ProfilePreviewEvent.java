package com.bytedance.android.live.profit.player.profilepreview;

import X.AbstractC955140aqz;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ProfilePreviewEvent {
    public final EventType LIZ;
    public final AbstractC955140aqz LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ProfilePreviewEvent) {
            return CheckNpe.checkEqual(((ProfilePreviewEvent) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ProfilePreviewEvent:%s,%s", LIZ());
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class EventType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ EventType[] $VALUES;
        public static final EventType EnterEnd;
        public static final EventType EnterStart;
        public static final EventType ExitEnd;
        public static final EventType ExitStart;

        public static EnumEntries<EventType> getEntries() {
            return $ENTRIES;
        }

        public static EventType[] values() {
            return (EventType[]) $VALUES.clone();
        }

        static {
            EventType eventType = new EventType("EnterStart", 0);
            EnterStart = eventType;
            EventType eventType2 = new EventType("EnterEnd", 1);
            EnterEnd = eventType2;
            EventType eventType3 = new EventType("ExitStart", 2);
            ExitStart = eventType3;
            EventType eventType4 = new EventType("ExitEnd", 3);
            ExitEnd = eventType4;
            EventType[] eventTypeArr = {eventType, eventType2, eventType3, eventType4};
            $VALUES = eventTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(eventTypeArr);
        }

        public static EventType valueOf(String str) {
            return (EventType) Enum.valueOf(EventType.class, str);
        }

        public EventType(String str, int i) {
        }
    }

    public ProfilePreviewEvent(EventType type, AbstractC955140aqz data) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = type;
        this.LIZIZ = data;
    }
}
