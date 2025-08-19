package com.bytedance.android.ec.window.base.product.lynxcard;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class ECLynxCardEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ECLynxCardEvent[] $VALUES;
    public static final ECLynxCardEvent FAILED;
    public static final ECLynxCardEvent TIMEOUT;

    public static EnumEntries<ECLynxCardEvent> getEntries() {
        return $ENTRIES;
    }

    public static ECLynxCardEvent[] values() {
        return (ECLynxCardEvent[]) $VALUES.clone();
    }

    static {
        ECLynxCardEvent eCLynxCardEvent = new ECLynxCardEvent("FAILED", 0);
        FAILED = eCLynxCardEvent;
        ECLynxCardEvent eCLynxCardEvent2 = new ECLynxCardEvent("TIMEOUT", 1);
        TIMEOUT = eCLynxCardEvent2;
        ECLynxCardEvent[] eCLynxCardEventArr = {eCLynxCardEvent, eCLynxCardEvent2};
        $VALUES = eCLynxCardEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(eCLynxCardEventArr);
    }

    public static ECLynxCardEvent valueOf(String str) {
        return (ECLynxCardEvent) Enum.valueOf(ECLynxCardEvent.class, str);
    }

    public ECLynxCardEvent(String str, int i) {
    }
}
