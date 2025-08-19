package com.bytedance.android.live.liveinteract.voicechat.interactacting;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class InteractActingStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InteractActingStatus[] $VALUES;
    public static final InteractActingStatus END;
    public static final InteractActingStatus START;
    public static final InteractActingStatus UNKNOWN;
    public final int value;

    public static EnumEntries<InteractActingStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static InteractActingStatus[] values() {
        return (InteractActingStatus[]) $VALUES.clone();
    }

    static {
        InteractActingStatus interactActingStatus = new InteractActingStatus("UNKNOWN", 0, 0);
        UNKNOWN = interactActingStatus;
        InteractActingStatus interactActingStatus2 = new InteractActingStatus("START", 1, 1);
        START = interactActingStatus2;
        InteractActingStatus interactActingStatus3 = new InteractActingStatus("END", 2, 2);
        END = interactActingStatus3;
        InteractActingStatus[] interactActingStatusArr = {interactActingStatus, interactActingStatus2, interactActingStatus3};
        $VALUES = interactActingStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(interactActingStatusArr);
    }

    public static InteractActingStatus valueOf(String str) {
        return (InteractActingStatus) Enum.valueOf(InteractActingStatus.class, str);
    }

    public InteractActingStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
