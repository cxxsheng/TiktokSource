package com.bytedance.android.live.broadcast.business;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class InteractionPluginType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InteractionPluginType[] $VALUES;
    public static final InteractionPluginType INTERACTION_PLUGIN_TYPE_GAMEPLUS;
    public static final InteractionPluginType INTERACTION_PLUGIN_TYPE_LOKI;
    public static final InteractionPluginType INTERACTION_PLUGIN_TYPE_OPENPLATFORMDEV;
    public static final InteractionPluginType INTERACTION_PLUGIN_TYPE_UNKNOWN;

    public static EnumEntries<InteractionPluginType> getEntries() {
        return $ENTRIES;
    }

    public static InteractionPluginType[] values() {
        return (InteractionPluginType[]) $VALUES.clone();
    }

    static {
        InteractionPluginType interactionPluginType = new InteractionPluginType("INTERACTION_PLUGIN_TYPE_UNKNOWN", 0);
        INTERACTION_PLUGIN_TYPE_UNKNOWN = interactionPluginType;
        InteractionPluginType interactionPluginType2 = new InteractionPluginType("INTERACTION_PLUGIN_TYPE_OPENPLATFORMDEV", 1);
        INTERACTION_PLUGIN_TYPE_OPENPLATFORMDEV = interactionPluginType2;
        InteractionPluginType interactionPluginType3 = new InteractionPluginType("INTERACTION_PLUGIN_TYPE_LOKI", 2);
        INTERACTION_PLUGIN_TYPE_LOKI = interactionPluginType3;
        InteractionPluginType interactionPluginType4 = new InteractionPluginType("INTERACTION_PLUGIN_TYPE_GAMEPLUS", 3);
        INTERACTION_PLUGIN_TYPE_GAMEPLUS = interactionPluginType4;
        InteractionPluginType[] interactionPluginTypeArr = {interactionPluginType, interactionPluginType2, interactionPluginType3, interactionPluginType4};
        $VALUES = interactionPluginTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(interactionPluginTypeArr);
    }

    public static InteractionPluginType valueOf(String str) {
        return (InteractionPluginType) Enum.valueOf(InteractionPluginType.class, str);
    }

    public InteractionPluginType(String str, int i) {
    }
}
