package com.bytedance.android.format.live.rips.interaction.cleanscreen.message;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class PanelState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PanelState[] $VALUES;
    public static final PanelState COLLAPSED;
    public static final PanelState EXPANDED;

    public static EnumEntries<PanelState> getEntries() {
        return $ENTRIES;
    }

    public static PanelState[] values() {
        return (PanelState[]) $VALUES.clone();
    }

    static {
        PanelState panelState = new PanelState("EXPANDED", 0);
        EXPANDED = panelState;
        PanelState panelState2 = new PanelState("COLLAPSED", 1);
        COLLAPSED = panelState2;
        PanelState[] panelStateArr = {panelState, panelState2};
        $VALUES = panelStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(panelStateArr);
    }

    public static PanelState valueOf(String str) {
        return (PanelState) Enum.valueOf(PanelState.class, str);
    }

    public PanelState(String str, int i) {
    }
}
