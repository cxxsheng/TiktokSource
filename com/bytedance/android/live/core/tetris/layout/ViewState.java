package com.bytedance.android.live.core.tetris.layout;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ViewState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ViewState[] $VALUES;
    public static final ViewState CREATED;
    public static final ViewState CREATING;
    public static final ViewState UN_CREATED;
    public static final ViewState USING;

    public static EnumEntries<ViewState> getEntries() {
        return $ENTRIES;
    }

    public static ViewState[] values() {
        return (ViewState[]) $VALUES.clone();
    }

    static {
        ViewState viewState = new ViewState("UN_CREATED", 0);
        UN_CREATED = viewState;
        ViewState viewState2 = new ViewState("CREATING", 1);
        CREATING = viewState2;
        ViewState viewState3 = new ViewState("CREATED", 2);
        CREATED = viewState3;
        ViewState viewState4 = new ViewState("USING", 3);
        USING = viewState4;
        ViewState[] viewStateArr = {viewState, viewState2, viewState3, viewState4};
        $VALUES = viewStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(viewStateArr);
    }

    public static ViewState valueOf(String str) {
        return (ViewState) Enum.valueOf(ViewState.class, str);
    }

    public ViewState(String str, int i) {
    }
}
