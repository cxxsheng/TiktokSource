package com.bytedance.android.live.broadcastgame.api.openplatform;

import X.C1431240nEt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class PluginType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PluginType[] $VALUES;
    public static final C1431240nEt Companion;
    public static final PluginType LYNX;
    public static final PluginType MINI_APP;
    public static final PluginType SONIC_GAME;
    public static final PluginType UNKNOWN_TYPE;
    public final int value;

    public static EnumEntries<PluginType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PluginType[] values() {
        return (PluginType[]) $VALUES.clone();
    }

    static {
        PluginType pluginType = new PluginType("LYNX", 0, 13);
        LYNX = pluginType;
        PluginType pluginType2 = new PluginType("MINI_APP", 1, 1);
        MINI_APP = pluginType2;
        PluginType pluginType3 = new PluginType("SONIC_GAME", 2, 16);
        SONIC_GAME = pluginType3;
        PluginType pluginType4 = new PluginType("UNKNOWN_TYPE", 3, 0);
        UNKNOWN_TYPE = pluginType4;
        PluginType[] pluginTypeArr = {pluginType, pluginType2, pluginType3, pluginType4};
        $VALUES = pluginTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pluginTypeArr);
        Companion = new C1431240nEt();
    }

    public static PluginType valueOf(String str) {
        return (PluginType) Enum.valueOf(PluginType.class, str);
    }

    public PluginType(String str, int i, int i2) {
        this.value = i2;
    }
}
