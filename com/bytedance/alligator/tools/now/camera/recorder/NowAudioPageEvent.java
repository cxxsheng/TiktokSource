package com.bytedance.alligator.tools.now.camera.recorder;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class NowAudioPageEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NowAudioPageEvent[] $VALUES;
    public static final NowAudioPageEvent PUBLISH;
    public static final NowAudioPageEvent RECORD;

    public static EnumEntries<NowAudioPageEvent> getEntries() {
        return $ENTRIES;
    }

    public static NowAudioPageEvent[] values() {
        return (NowAudioPageEvent[]) $VALUES.clone();
    }

    static {
        NowAudioPageEvent nowAudioPageEvent = new NowAudioPageEvent("RECORD", 0);
        RECORD = nowAudioPageEvent;
        NowAudioPageEvent nowAudioPageEvent2 = new NowAudioPageEvent("PUBLISH", 1);
        PUBLISH = nowAudioPageEvent2;
        NowAudioPageEvent[] nowAudioPageEventArr = {nowAudioPageEvent, nowAudioPageEvent2};
        $VALUES = nowAudioPageEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nowAudioPageEventArr);
    }

    public static NowAudioPageEvent valueOf(String str) {
        return (NowAudioPageEvent) Enum.valueOf(NowAudioPageEvent.class, str);
    }

    public NowAudioPageEvent(String str, int i) {
    }
}
