package com.bytedance.android.livesdk.interactivity.api.publicscreenpanel.enums;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class PanelItemSymbol {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PanelItemSymbol[] $VALUES;
    public static final PanelItemSymbol COMMENT_CONTROL_MODE;
    public static final PanelItemSymbol CREATE_CHAT_CHANNEL;
    public static final PanelItemSymbol LINK_MIC;
    public static final PanelItemSymbol MARK_USER;
    public static final PanelItemSymbol OPEN_MICROAPP_SYMBOL;
    public static final PanelItemSymbol OPEN_PROFILE_SYMBOL;
    public static final PanelItemSymbol OPEN_VIDEO_SYMBOL;
    public static final PanelItemSymbol PIN_COMMENT_SYMBOL;
    public static final PanelItemSymbol PIN_ROOMMESSAGE;
    public static final PanelItemSymbol PUBLIC_SCREEN_HELPER;
    public static final PanelItemSymbol PUBLIC_SCREEN_STYLE_SYMBOL;
    public static final PanelItemSymbol REPLY;
    public static final PanelItemSymbol REPLY_AND_PIN_SYMBOL;
    public static final PanelItemSymbol SECRET_CHAT;
    public PanelItemShowArea area;
    public final long id;
    public long priority;

    public static EnumEntries<PanelItemSymbol> getEntries() {
        return $ENTRIES;
    }

    public final PanelItemShowArea getArea() {
        return this.area;
    }

    public final long getId() {
        return this.id;
    }

    public final long getPriority() {
        return this.priority;
    }

    public static PanelItemSymbol[] values() {
        return (PanelItemSymbol[]) $VALUES.clone();
    }

    static {
        PanelItemShowArea panelItemShowArea = PanelItemShowArea.TOP;
        PanelItemSymbol panelItemSymbol = new PanelItemSymbol("OPEN_PROFILE_SYMBOL", 0, 1L, 1000L, panelItemShowArea);
        OPEN_PROFILE_SYMBOL = panelItemSymbol;
        PanelItemSymbol panelItemSymbol2 = new PanelItemSymbol("REPLY", 1, 2L, 900L, panelItemShowArea);
        REPLY = panelItemSymbol2;
        PanelItemSymbol panelItemSymbol3 = new PanelItemSymbol("PIN_COMMENT_SYMBOL", 2, 3L, 800L, panelItemShowArea);
        PIN_COMMENT_SYMBOL = panelItemSymbol3;
        PanelItemSymbol panelItemSymbol4 = new PanelItemSymbol("SECRET_CHAT", 3, 4L, 700L, panelItemShowArea);
        SECRET_CHAT = panelItemSymbol4;
        PanelItemShowArea panelItemShowArea2 = PanelItemShowArea.MIDDLE;
        PanelItemSymbol panelItemSymbol5 = new PanelItemSymbol("REPLY_AND_PIN_SYMBOL", 4, 101L, 1000L, panelItemShowArea2);
        REPLY_AND_PIN_SYMBOL = panelItemSymbol5;
        PanelItemSymbol panelItemSymbol6 = new PanelItemSymbol("PIN_ROOMMESSAGE", 5, 102L, 900L, panelItemShowArea2);
        PIN_ROOMMESSAGE = panelItemSymbol6;
        PanelItemSymbol panelItemSymbol7 = new PanelItemSymbol("MARK_USER", 6, 103L, 800L, panelItemShowArea2);
        MARK_USER = panelItemSymbol7;
        PanelItemSymbol panelItemSymbol8 = new PanelItemSymbol("LINK_MIC", 7, 104L, 700L, panelItemShowArea2);
        LINK_MIC = panelItemSymbol8;
        PanelItemSymbol panelItemSymbol9 = new PanelItemSymbol("OPEN_VIDEO_SYMBOL", 8, 105L, 600L, panelItemShowArea2);
        OPEN_VIDEO_SYMBOL = panelItemSymbol9;
        PanelItemSymbol panelItemSymbol10 = new PanelItemSymbol("OPEN_MICROAPP_SYMBOL", 9, 106L, 500L, panelItemShowArea2);
        OPEN_MICROAPP_SYMBOL = panelItemSymbol10;
        PanelItemSymbol panelItemSymbol11 = new PanelItemSymbol("PUBLIC_SCREEN_HELPER", 10, 107L, 950L, panelItemShowArea2);
        PUBLIC_SCREEN_HELPER = panelItemSymbol11;
        PanelItemShowArea panelItemShowArea3 = PanelItemShowArea.BOTTOM;
        PanelItemSymbol panelItemSymbol12 = new PanelItemSymbol("PUBLIC_SCREEN_STYLE_SYMBOL", 11, 201L, 1000L, panelItemShowArea3);
        PUBLIC_SCREEN_STYLE_SYMBOL = panelItemSymbol12;
        PanelItemSymbol panelItemSymbol13 = new PanelItemSymbol("COMMENT_CONTROL_MODE", 12, 202L, 900L, panelItemShowArea3);
        COMMENT_CONTROL_MODE = panelItemSymbol13;
        PanelItemSymbol panelItemSymbol14 = new PanelItemSymbol("CREATE_CHAT_CHANNEL", 13, 203L, 1100L, panelItemShowArea3);
        CREATE_CHAT_CHANNEL = panelItemSymbol14;
        PanelItemSymbol[] panelItemSymbolArr = {panelItemSymbol, panelItemSymbol2, panelItemSymbol3, panelItemSymbol4, panelItemSymbol5, panelItemSymbol6, panelItemSymbol7, panelItemSymbol8, panelItemSymbol9, panelItemSymbol10, panelItemSymbol11, panelItemSymbol12, panelItemSymbol13, panelItemSymbol14};
        $VALUES = panelItemSymbolArr;
        $ENTRIES = EnumEntriesKt.enumEntries(panelItemSymbolArr);
    }

    public final void setPriority(long j) {
        this.priority = j;
    }

    public final void setArea(PanelItemShowArea panelItemShowArea) {
        Intrinsics.checkNotNullParameter(panelItemShowArea, "<set-?>");
        this.area = panelItemShowArea;
    }

    public static PanelItemSymbol valueOf(String str) {
        return (PanelItemSymbol) Enum.valueOf(PanelItemSymbol.class, str);
    }

    public PanelItemSymbol(String str, int i, long j, long j2, PanelItemShowArea panelItemShowArea) {
        this.id = j;
        this.priority = j2;
        this.area = panelItemShowArea;
    }
}
