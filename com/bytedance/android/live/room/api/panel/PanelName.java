package com.bytedance.android.live.room.api.panel;

import X.C1481550oY2;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class PanelName {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PanelName[] $VALUES;
    public static final PanelName AudienceList;
    public static final C1481550oY2 Companion;
    public static final PanelName GameCp;
    public static final PanelName LongPress;
    public static final PanelName More;
    public static final PanelName Predictor;
    public static final PanelName Profile;
    public static final PanelName PublicScreenOperatePanel;
    public static final PanelName RightCard;
    public static final PanelName UnKnown;
    public final String panelName;

    public static EnumEntries<PanelName> getEntries() {
        return $ENTRIES;
    }

    public final String getPanelName() {
        return this.panelName;
    }

    public static PanelName[] values() {
        return (PanelName[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [X.0oY2] */
    static {
        PanelName panelName = new PanelName("UnKnown", 0, "unknown");
        UnKnown = panelName;
        PanelName panelName2 = new PanelName("Profile", 1, "profile");
        Profile = panelName2;
        PanelName panelName3 = new PanelName("LongPress", 2, "long_press");
        LongPress = panelName3;
        PanelName panelName4 = new PanelName("More", 3, "more");
        More = panelName4;
        PanelName panelName5 = new PanelName("AudienceList", 4, "audience_list");
        AudienceList = panelName5;
        PanelName panelName6 = new PanelName("RightCard", 5, "right_card");
        RightCard = panelName6;
        PanelName panelName7 = new PanelName("GameCp", 6, "game_cp");
        GameCp = panelName7;
        PanelName panelName8 = new PanelName("Predictor", 7, "predictor");
        Predictor = panelName8;
        PanelName panelName9 = new PanelName("PublicScreenOperatePanel", 8, "public_screen_operate_panel");
        PublicScreenOperatePanel = panelName9;
        PanelName[] panelNameArr = {panelName, panelName2, panelName3, panelName4, panelName5, panelName6, panelName7, panelName8, panelName9};
        $VALUES = panelNameArr;
        $ENTRIES = EnumEntriesKt.enumEntries(panelNameArr);
        Companion = new Object() { // from class: X.0oY2
        };
    }

    public static PanelName valueOf(String str) {
        return (PanelName) Enum.valueOf(PanelName.class, str);
    }

    public PanelName(String str, int i, String str2) {
        this.panelName = str2;
    }
}
