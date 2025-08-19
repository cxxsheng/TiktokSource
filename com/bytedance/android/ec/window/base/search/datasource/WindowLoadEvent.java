package com.bytedance.android.ec.window.base.search.datasource;

import X.C0NTJ;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class WindowLoadEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WindowLoadEvent[] $VALUES;
    public static final C0NTJ Companion;
    public static final WindowLoadEvent NORMAL;
    public static final WindowLoadEvent RECOMMEND_ON_LESS_RESULT;
    public static final WindowLoadEvent RECOMMEND_ON_NO_RESULT;

    public static EnumEntries<WindowLoadEvent> getEntries() {
        return $ENTRIES;
    }

    public static WindowLoadEvent[] values() {
        return (WindowLoadEvent[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0NTJ] */
    static {
        WindowLoadEvent windowLoadEvent = new WindowLoadEvent("NORMAL", 0);
        NORMAL = windowLoadEvent;
        WindowLoadEvent windowLoadEvent2 = new WindowLoadEvent("RECOMMEND_ON_NO_RESULT", 1);
        RECOMMEND_ON_NO_RESULT = windowLoadEvent2;
        WindowLoadEvent windowLoadEvent3 = new WindowLoadEvent("RECOMMEND_ON_LESS_RESULT", 2);
        RECOMMEND_ON_LESS_RESULT = windowLoadEvent3;
        WindowLoadEvent[] windowLoadEventArr = {windowLoadEvent, windowLoadEvent2, windowLoadEvent3};
        $VALUES = windowLoadEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(windowLoadEventArr);
        Companion = new Object() { // from class: X.0NTJ
        };
    }

    public static WindowLoadEvent valueOf(String str) {
        return (WindowLoadEvent) Enum.valueOf(WindowLoadEvent.class, str);
    }

    public WindowLoadEvent(String str, int i) {
    }
}
