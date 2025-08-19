package com.bytedance.android.livesdk.chatroom.event;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes34.dex */
public final class ToolbarClearScreenEvent {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public Source LIZJ = Source.Default;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Source {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Source[] $VALUES;
        public static final Source Default;
        public static final Source PreviewEntrance;
        public static final Source SlideRoom;

        public static EnumEntries<Source> getEntries() {
            return $ENTRIES;
        }

        public static Source[] values() {
            return (Source[]) $VALUES.clone();
        }

        static {
            Source source = new Source("Default", 0);
            Default = source;
            Source source2 = new Source("SlideRoom", 1);
            SlideRoom = source2;
            Source source3 = new Source("PreviewEntrance", 2);
            PreviewEntrance = source3;
            Source[] sourceArr = {source, source2, source3};
            $VALUES = sourceArr;
            $ENTRIES = EnumEntriesKt.enumEntries(sourceArr);
        }

        public static Source valueOf(String str) {
            return (Source) Enum.valueOf(Source.class, str);
        }

        public Source(String str, int i) {
        }
    }

    public ToolbarClearScreenEvent(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
