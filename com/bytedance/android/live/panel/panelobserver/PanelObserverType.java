package com.bytedance.android.live.panel.panelobserver;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class PanelObserverType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PanelObserverType[] $VALUES;
    public static final PanelObserverType CoverObserver;
    public final String type = "CoverObserver";

    public static EnumEntries<PanelObserverType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static PanelObserverType[] values() {
        return (PanelObserverType[]) $VALUES.clone();
    }

    static {
        PanelObserverType panelObserverType = new PanelObserverType();
        CoverObserver = panelObserverType;
        PanelObserverType[] panelObserverTypeArr = {panelObserverType};
        $VALUES = panelObserverTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(panelObserverTypeArr);
    }

    public static PanelObserverType valueOf(String str) {
        return (PanelObserverType) Enum.valueOf(PanelObserverType.class, str);
    }
}
