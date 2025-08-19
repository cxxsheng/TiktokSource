package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class ScrollGuideStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ScrollGuideStatus[] $VALUES;
    public static final Companion Companion;
    public static final ScrollGuideStatus IDLE = new ScrollGuideStatus("IDLE", 0);
    public static final ScrollGuideStatus SHOW = new ScrollGuideStatus("SHOW", 1);
    public static final ScrollGuideStatus END = new ScrollGuideStatus("END", 2);

    public static final /* synthetic */ ScrollGuideStatus[] $values() {
        return new ScrollGuideStatus[]{IDLE, SHOW, END};
    }

    public static EnumEntries<ScrollGuideStatus> getEntries() {
        return $ENTRIES;
    }

    public static ScrollGuideStatus[] values() {
        return (ScrollGuideStatus[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ScrollGuideStatus$Companion] */
    static {
        ScrollGuideStatus[] scrollGuideStatusArr$values = $values();
        $VALUES = scrollGuideStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(scrollGuideStatusArr$values);
        Companion = new Object() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ScrollGuideStatus.Companion
            public final ScrollGuideStatus fromOrdinal(int i) {
                for (ScrollGuideStatus scrollGuideStatus : ScrollGuideStatus.values()) {
                    if (scrollGuideStatus.ordinal() == i) {
                        return scrollGuideStatus;
                    }
                }
                return ScrollGuideStatus.IDLE;
            }
        };
    }

    public static ScrollGuideStatus valueOf(String str) {
        return (ScrollGuideStatus) Enum.valueOf(ScrollGuideStatus.class, str);
    }

    public ScrollGuideStatus(String str, int i) {
    }
}
