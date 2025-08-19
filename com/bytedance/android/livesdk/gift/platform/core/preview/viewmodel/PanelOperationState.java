package com.bytedance.android.livesdk.gift.platform.core.preview.viewmodel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class PanelOperationState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PanelOperationState[] $VALUES;
    public static final PanelOperationState Add;
    public static final PanelOperationState Remove;
    public static final PanelOperationState Top;
    public static final PanelOperationState UNKNOWN;

    public static EnumEntries<PanelOperationState> getEntries() {
        return $ENTRIES;
    }

    public static PanelOperationState[] values() {
        return (PanelOperationState[]) $VALUES.clone();
    }

    static {
        PanelOperationState panelOperationState = new PanelOperationState("UNKNOWN", 0);
        UNKNOWN = panelOperationState;
        PanelOperationState panelOperationState2 = new PanelOperationState("Add", 1);
        Add = panelOperationState2;
        PanelOperationState panelOperationState3 = new PanelOperationState("Remove", 2);
        Remove = panelOperationState3;
        PanelOperationState panelOperationState4 = new PanelOperationState("Top", 3);
        Top = panelOperationState4;
        PanelOperationState[] panelOperationStateArr = {panelOperationState, panelOperationState2, panelOperationState3, panelOperationState4};
        $VALUES = panelOperationStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(panelOperationStateArr);
    }

    public static PanelOperationState valueOf(String str) {
        return (PanelOperationState) Enum.valueOf(PanelOperationState.class, str);
    }

    public PanelOperationState(String str, int i) {
    }
}
