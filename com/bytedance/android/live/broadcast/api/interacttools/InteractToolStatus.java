package com.bytedance.android.live.broadcast.api.interacttools;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class InteractToolStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InteractToolStatus[] $VALUES;
    public static final InteractToolStatus END;
    public static final InteractToolStatus START;

    public static EnumEntries<InteractToolStatus> getEntries() {
        return $ENTRIES;
    }

    public static InteractToolStatus[] values() {
        return (InteractToolStatus[]) $VALUES.clone();
    }

    static {
        InteractToolStatus interactToolStatus = new InteractToolStatus("START", 0);
        START = interactToolStatus;
        InteractToolStatus interactToolStatus2 = new InteractToolStatus("END", 1);
        END = interactToolStatus2;
        InteractToolStatus[] interactToolStatusArr = {interactToolStatus, interactToolStatus2};
        $VALUES = interactToolStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(interactToolStatusArr);
    }

    public static InteractToolStatus valueOf(String str) {
        return (InteractToolStatus) Enum.valueOf(InteractToolStatus.class, str);
    }

    public InteractToolStatus(String str, int i) {
    }
}
