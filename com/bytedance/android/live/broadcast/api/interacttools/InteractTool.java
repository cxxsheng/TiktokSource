package com.bytedance.android.live.broadcast.api.interacttools;

import X.C1424860n4b;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes25.dex */
public interface InteractTool {
    String LIZ();

    String LIZIZ();

    InteractionPluginType LIZJ();

    C1424860n4b LIZLLL();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class InteractionPluginType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ InteractionPluginType[] $VALUES;
        public static final InteractionPluginType Effect;
        public static final InteractionPluginType Lynx;
        public static final InteractionPluginType MiniApp;
        public static final InteractionPluginType Unknown;

        public static EnumEntries<InteractionPluginType> getEntries() {
            return $ENTRIES;
        }

        public static InteractionPluginType[] values() {
            return (InteractionPluginType[]) $VALUES.clone();
        }

        static {
            InteractionPluginType interactionPluginType = new InteractionPluginType("Unknown", 0);
            Unknown = interactionPluginType;
            InteractionPluginType interactionPluginType2 = new InteractionPluginType("MiniApp", 1);
            MiniApp = interactionPluginType2;
            InteractionPluginType interactionPluginType3 = new InteractionPluginType("Effect", 2);
            Effect = interactionPluginType3;
            InteractionPluginType interactionPluginType4 = new InteractionPluginType("Lynx", 3);
            Lynx = interactionPluginType4;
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
}
