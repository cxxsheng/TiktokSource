package com.bytedance.android.ec.adapter.api.handler.viewinterface.sti;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class IECExternalEntryEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IECExternalEntryEvent[] $VALUES;
    public static final IECExternalEntryEvent End;
    public static final IECExternalEntryEvent Skip;
    public static final IECExternalEntryEvent Start;

    public static EnumEntries<IECExternalEntryEvent> getEntries() {
        return $ENTRIES;
    }

    public static IECExternalEntryEvent[] values() {
        return (IECExternalEntryEvent[]) $VALUES.clone();
    }

    static {
        IECExternalEntryEvent iECExternalEntryEvent = new IECExternalEntryEvent("Start", 0);
        Start = iECExternalEntryEvent;
        IECExternalEntryEvent iECExternalEntryEvent2 = new IECExternalEntryEvent("End", 1);
        End = iECExternalEntryEvent2;
        IECExternalEntryEvent iECExternalEntryEvent3 = new IECExternalEntryEvent("Skip", 2);
        Skip = iECExternalEntryEvent3;
        IECExternalEntryEvent[] iECExternalEntryEventArr = {iECExternalEntryEvent, iECExternalEntryEvent2, iECExternalEntryEvent3};
        $VALUES = iECExternalEntryEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iECExternalEntryEventArr);
    }

    public static IECExternalEntryEvent valueOf(String str) {
        return (IECExternalEntryEvent) Enum.valueOf(IECExternalEntryEvent.class, str);
    }

    public IECExternalEntryEvent(String str, int i) {
    }
}
