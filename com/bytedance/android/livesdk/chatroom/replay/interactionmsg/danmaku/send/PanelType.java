package com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.send;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class PanelType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PanelType[] $VALUES;
    public static final PanelType EMOJI;
    public static final PanelType KEYBOARD;
    public static final PanelType NONE;

    public static EnumEntries<PanelType> getEntries() {
        return $ENTRIES;
    }

    public static PanelType[] values() {
        return (PanelType[]) $VALUES.clone();
    }

    static {
        PanelType panelType = new PanelType("NONE", 0);
        NONE = panelType;
        PanelType panelType2 = new PanelType("KEYBOARD", 1);
        KEYBOARD = panelType2;
        PanelType panelType3 = new PanelType("EMOJI", 2);
        EMOJI = panelType3;
        PanelType[] panelTypeArr = {panelType, panelType2, panelType3};
        $VALUES = panelTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(panelTypeArr);
    }

    public static PanelType valueOf(String str) {
        return (PanelType) Enum.valueOf(PanelType.class, str);
    }

    public PanelType(String str, int i) {
    }
}
