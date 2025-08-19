package com.bytedance.alligator.tools.now.camera.recorder;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes30.dex */
public final class NowCameraRecordEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NowCameraRecordEvent[] $VALUES;
    public static final NowCameraRecordEvent END;
    public static final NowCameraRecordEvent IDLE;
    public static final NowCameraRecordEvent RECORDING;
    public static final NowCameraRecordEvent START;

    public static EnumEntries<NowCameraRecordEvent> getEntries() {
        return $ENTRIES;
    }

    public static NowCameraRecordEvent[] values() {
        return (NowCameraRecordEvent[]) $VALUES.clone();
    }

    static {
        NowCameraRecordEvent nowCameraRecordEvent = new NowCameraRecordEvent("IDLE", 0);
        IDLE = nowCameraRecordEvent;
        NowCameraRecordEvent nowCameraRecordEvent2 = new NowCameraRecordEvent("START", 1);
        START = nowCameraRecordEvent2;
        NowCameraRecordEvent nowCameraRecordEvent3 = new NowCameraRecordEvent("RECORDING", 2);
        RECORDING = nowCameraRecordEvent3;
        NowCameraRecordEvent nowCameraRecordEvent4 = new NowCameraRecordEvent("END", 3);
        END = nowCameraRecordEvent4;
        NowCameraRecordEvent[] nowCameraRecordEventArr = {nowCameraRecordEvent, nowCameraRecordEvent2, nowCameraRecordEvent3, nowCameraRecordEvent4};
        $VALUES = nowCameraRecordEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nowCameraRecordEventArr);
    }

    public static NowCameraRecordEvent valueOf(String str) {
        return (NowCameraRecordEvent) Enum.valueOf(NowCameraRecordEvent.class, str);
    }

    public NowCameraRecordEvent(String str, int i) {
    }
}
