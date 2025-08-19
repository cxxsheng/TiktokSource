package com.bytedance.android.livesdk.chatroom.gamestickerv2.componentv2;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ComponentState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ComponentState[] $VALUES;
    public static final ComponentState FAIL;
    public static final ComponentState LOADING;
    public static final ComponentState NONE;
    public static final ComponentState SUCCESS;

    public static EnumEntries<ComponentState> getEntries() {
        return $ENTRIES;
    }

    public static ComponentState[] values() {
        return (ComponentState[]) $VALUES.clone();
    }

    static {
        ComponentState componentState = new ComponentState("NONE", 0);
        NONE = componentState;
        ComponentState componentState2 = new ComponentState("LOADING", 1);
        LOADING = componentState2;
        ComponentState componentState3 = new ComponentState("SUCCESS", 2);
        SUCCESS = componentState3;
        ComponentState componentState4 = new ComponentState("FAIL", 3);
        FAIL = componentState4;
        ComponentState[] componentStateArr = {componentState, componentState2, componentState3, componentState4};
        $VALUES = componentStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(componentStateArr);
    }

    public static ComponentState valueOf(String str) {
        return (ComponentState) Enum.valueOf(ComponentState.class, str);
    }

    public ComponentState(String str, int i) {
    }
}
