package com.bytedance.android.livesdk.interactivity.comment.input.framework;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class PanelType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PanelType[] $VALUES;
    public static final PanelType AUDIO_COMMENT;
    public static final PanelType EMOJI;
    public static final PanelType KEYBOARD;
    public static final PanelType NONE;
    public static final PanelType RECOMMEND_EMOJI;
    public static final PanelType RIGHTS;
    public static final PanelType SCREEN_CHAT;
    public static final PanelType VIDEO_COMMENT;
    public final String typeName;

    public static EnumEntries<PanelType> getEntries() {
        return $ENTRIES;
    }

    public final String getTypeName() {
        return this.typeName;
    }

    public static PanelType[] values() {
        return (PanelType[]) $VALUES.clone();
    }

    static {
        PanelType panelType = new PanelType("NONE", 0, "none");
        NONE = panelType;
        PanelType panelType2 = new PanelType("KEYBOARD", 1, "keyboard");
        KEYBOARD = panelType2;
        PanelType panelType3 = new PanelType("RIGHTS", 2, "rights");
        RIGHTS = panelType3;
        PanelType panelType4 = new PanelType("EMOJI", 3, "emoji");
        EMOJI = panelType4;
        PanelType panelType5 = new PanelType("SCREEN_CHAT", 4, "screen_chat");
        SCREEN_CHAT = panelType5;
        PanelType panelType6 = new PanelType("RECOMMEND_EMOJI", 5, "recommend emoji");
        RECOMMEND_EMOJI = panelType6;
        PanelType panelType7 = new PanelType("VIDEO_COMMENT", 6, "video_comment");
        VIDEO_COMMENT = panelType7;
        PanelType panelType8 = new PanelType("AUDIO_COMMENT", 7, "audio_comment");
        AUDIO_COMMENT = panelType8;
        PanelType[] panelTypeArr = {panelType, panelType2, panelType3, panelType4, panelType5, panelType6, panelType7, panelType8};
        $VALUES = panelTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(panelTypeArr);
    }

    public static PanelType valueOf(String str) {
        return (PanelType) Enum.valueOf(PanelType.class, str);
    }

    public PanelType(String str, int i, String str2) {
        this.typeName = str2;
    }
}
