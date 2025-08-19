package com.bytedance.android.live.broadcast.business;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class PluginState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PluginState[] $VALUES;
    public static final PluginState CLOSE;
    public static final PluginState CLOSE_ALL;
    public static final PluginState HIDE;
    public static final PluginState SHOW;
    public static final PluginState START;

    public static EnumEntries<PluginState> getEntries() {
        return $ENTRIES;
    }

    public static PluginState[] values() {
        return (PluginState[]) $VALUES.clone();
    }

    static {
        PluginState pluginState = new PluginState("START", 0);
        START = pluginState;
        PluginState pluginState2 = new PluginState("CLOSE", 1);
        CLOSE = pluginState2;
        PluginState pluginState3 = new PluginState("CLOSE_ALL", 2);
        CLOSE_ALL = pluginState3;
        PluginState pluginState4 = new PluginState("SHOW", 3);
        SHOW = pluginState4;
        PluginState pluginState5 = new PluginState("HIDE", 4);
        HIDE = pluginState5;
        PluginState[] pluginStateArr = {pluginState, pluginState2, pluginState3, pluginState4, pluginState5};
        $VALUES = pluginStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pluginStateArr);
    }

    public static PluginState valueOf(String str) {
        return (PluginState) Enum.valueOf(PluginState.class, str);
    }

    public PluginState(String str, int i) {
    }
}
