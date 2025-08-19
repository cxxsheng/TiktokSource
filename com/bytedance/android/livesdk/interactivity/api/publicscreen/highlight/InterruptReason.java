package com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class InterruptReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InterruptReason[] $VALUES;
    public static final InterruptReason OtherHighPriorityCompShow;
    public static final InterruptReason TheSameTypeCompWannaShow;

    public static EnumEntries<InterruptReason> getEntries() {
        return $ENTRIES;
    }

    public static InterruptReason[] values() {
        return (InterruptReason[]) $VALUES.clone();
    }

    static {
        InterruptReason interruptReason = new InterruptReason("TheSameTypeCompWannaShow", 0);
        TheSameTypeCompWannaShow = interruptReason;
        InterruptReason interruptReason2 = new InterruptReason("OtherHighPriorityCompShow", 1);
        OtherHighPriorityCompShow = interruptReason2;
        InterruptReason[] interruptReasonArr = {interruptReason, interruptReason2};
        $VALUES = interruptReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(interruptReasonArr);
    }

    public static InterruptReason valueOf(String str) {
        return (InterruptReason) Enum.valueOf(InterruptReason.class, str);
    }

    public InterruptReason(String str, int i) {
    }
}
