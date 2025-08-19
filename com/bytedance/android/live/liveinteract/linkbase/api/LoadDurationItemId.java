package com.bytedance.android.live.liveinteract.linkbase.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class LoadDurationItemId {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LoadDurationItemId[] $VALUES;
    public static final LoadDurationItemId CHORUS_EMPTY_SEAT_LIST;
    public static final LoadDurationItemId CHORUS_GUEST_SEAT_LIST;
    public static final LoadDurationItemId HYBRIYD_MAIN_DID_CONSTRUCTOR;
    public static final LoadDurationItemId HYBRIYD_MAIN_DID_MOUNT;
    public static final LoadDurationItemId HYBRIYD_RENDER_DID_CONSTRUCTOR;
    public static final LoadDurationItemId HYBRIYD_RENDER_DID_MOUNT;
    public static final LoadDurationItemId JSB_RECEIVE_LAYOUT_INFO;
    public static final LoadDurationItemId JSB_RECEIVE_LINKMIC_INFO;
    public static final LoadDurationItemId JSB_RECEIVE_USER_LIST;
    public static final LoadDurationItemId LYNX_ERCEIVE_LINKMIC_INFO;
    public static final LoadDurationItemId LYNX_RECEIVE_LAYOUT_INFO;
    public static final LoadDurationItemId LYNX_RECEIVE_USER_LIST;
    public static final LoadDurationItemId RENDER_LYNX_EMPTY_SEAT_LIST;
    public static final LoadDurationItemId RENDER_LYNX_GUEST_SEAT_LIST;
    public static final LoadDurationItemId RENDER_LYNX_LISTENER_USER_LIST_DATA;
    public static final LoadDurationItemId RENDER_LYNX_RECEIVE_FRAME_INFO;
    public static final LoadDurationItemId RENDER_LYNX_SETUP_DRAW_END;
    public static final LoadDurationItemId RENDER_LYNX_SWITCH_LAYOUT_END;
    public static final LoadDurationItemId RENDER_LYNX_UPDATE_DRAW_END;
    public static final LoadDurationItemId ROOM_BATTLE_START_LOAD;
    public static final LoadDurationItemId TEAM_FIGHT_FOREGROUND;
    public static final LoadDurationItemId TEAM_FIGHT_SCORE_BAR;
    public static final LoadDurationItemId TEAM_FIGHT_START_LOAD;
    public final String value;

    public static EnumEntries<LoadDurationItemId> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static LoadDurationItemId[] values() {
        return (LoadDurationItemId[]) $VALUES.clone();
    }

    static {
        LoadDurationItemId loadDurationItemId = new LoadDurationItemId("CHORUS_EMPTY_SEAT_LIST", 0, "chorus_empty_seat_list");
        CHORUS_EMPTY_SEAT_LIST = loadDurationItemId;
        LoadDurationItemId loadDurationItemId2 = new LoadDurationItemId("CHORUS_GUEST_SEAT_LIST", 1, "chorus_guest_seat_list");
        CHORUS_GUEST_SEAT_LIST = loadDurationItemId2;
        LoadDurationItemId loadDurationItemId3 = new LoadDurationItemId("TEAM_FIGHT_START_LOAD", 2, "team_fight_start_load");
        TEAM_FIGHT_START_LOAD = loadDurationItemId3;
        LoadDurationItemId loadDurationItemId4 = new LoadDurationItemId("ROOM_BATTLE_START_LOAD", 3, "room_battle_start_load");
        ROOM_BATTLE_START_LOAD = loadDurationItemId4;
        LoadDurationItemId loadDurationItemId5 = new LoadDurationItemId("TEAM_FIGHT_SCORE_BAR", 4, "team_fight_score_bar");
        TEAM_FIGHT_SCORE_BAR = loadDurationItemId5;
        LoadDurationItemId loadDurationItemId6 = new LoadDurationItemId("TEAM_FIGHT_FOREGROUND", 5, "team_fight_foreground");
        TEAM_FIGHT_FOREGROUND = loadDurationItemId6;
        LoadDurationItemId loadDurationItemId7 = new LoadDurationItemId("HYBRIYD_MAIN_DID_CONSTRUCTOR", 6, "hybriyd_main_did_constructor");
        HYBRIYD_MAIN_DID_CONSTRUCTOR = loadDurationItemId7;
        LoadDurationItemId loadDurationItemId8 = new LoadDurationItemId("HYBRIYD_RENDER_DID_CONSTRUCTOR", 7, "hybriyd_render_did_constructor");
        HYBRIYD_RENDER_DID_CONSTRUCTOR = loadDurationItemId8;
        LoadDurationItemId loadDurationItemId9 = new LoadDurationItemId("HYBRIYD_MAIN_DID_MOUNT", 8, "hybriyd_main_did_mount");
        HYBRIYD_MAIN_DID_MOUNT = loadDurationItemId9;
        LoadDurationItemId loadDurationItemId10 = new LoadDurationItemId("HYBRIYD_RENDER_DID_MOUNT", 9, "hybriyd_render_did_mount");
        HYBRIYD_RENDER_DID_MOUNT = loadDurationItemId10;
        LoadDurationItemId loadDurationItemId11 = new LoadDurationItemId("RENDER_LYNX_SETUP_DRAW_END", 10, "lynx_setup_draw_end");
        RENDER_LYNX_SETUP_DRAW_END = loadDurationItemId11;
        LoadDurationItemId loadDurationItemId12 = new LoadDurationItemId("RENDER_LYNX_UPDATE_DRAW_END", 11, "lynx_update_draw_end");
        RENDER_LYNX_UPDATE_DRAW_END = loadDurationItemId12;
        LoadDurationItemId loadDurationItemId13 = new LoadDurationItemId("JSB_RECEIVE_LINKMIC_INFO", 12, "jsb_receive_linkmic_info");
        JSB_RECEIVE_LINKMIC_INFO = loadDurationItemId13;
        LoadDurationItemId loadDurationItemId14 = new LoadDurationItemId("JSB_RECEIVE_LAYOUT_INFO", 13, "jsb_receive_layout_info");
        JSB_RECEIVE_LAYOUT_INFO = loadDurationItemId14;
        LoadDurationItemId loadDurationItemId15 = new LoadDurationItemId("JSB_RECEIVE_USER_LIST", 14, "jsb_receive_user_list");
        JSB_RECEIVE_USER_LIST = loadDurationItemId15;
        LoadDurationItemId loadDurationItemId16 = new LoadDurationItemId("LYNX_ERCEIVE_LINKMIC_INFO", 15, "lynx_receive_linkmic_info");
        LYNX_ERCEIVE_LINKMIC_INFO = loadDurationItemId16;
        LoadDurationItemId loadDurationItemId17 = new LoadDurationItemId("LYNX_RECEIVE_LAYOUT_INFO", 16, "lynx_receive_layout_info");
        LYNX_RECEIVE_LAYOUT_INFO = loadDurationItemId17;
        LoadDurationItemId loadDurationItemId18 = new LoadDurationItemId("LYNX_RECEIVE_USER_LIST", 17, "lynx_receive_user_list");
        LYNX_RECEIVE_USER_LIST = loadDurationItemId18;
        LoadDurationItemId loadDurationItemId19 = new LoadDurationItemId("RENDER_LYNX_EMPTY_SEAT_LIST", 18, "lynx_empty_seat_list");
        RENDER_LYNX_EMPTY_SEAT_LIST = loadDurationItemId19;
        LoadDurationItemId loadDurationItemId20 = new LoadDurationItemId("RENDER_LYNX_GUEST_SEAT_LIST", 19, "lynx_guest_seat_list");
        RENDER_LYNX_GUEST_SEAT_LIST = loadDurationItemId20;
        LoadDurationItemId loadDurationItemId21 = new LoadDurationItemId("RENDER_LYNX_LISTENER_USER_LIST_DATA", 20, "lynx_listener_user_list_data");
        RENDER_LYNX_LISTENER_USER_LIST_DATA = loadDurationItemId21;
        LoadDurationItemId loadDurationItemId22 = new LoadDurationItemId("RENDER_LYNX_SWITCH_LAYOUT_END", 21, "lynx_switch_layout_end");
        RENDER_LYNX_SWITCH_LAYOUT_END = loadDurationItemId22;
        LoadDurationItemId loadDurationItemId23 = new LoadDurationItemId("RENDER_LYNX_RECEIVE_FRAME_INFO", 22, "lynx_receive_frame_info");
        RENDER_LYNX_RECEIVE_FRAME_INFO = loadDurationItemId23;
        LoadDurationItemId[] loadDurationItemIdArr = {loadDurationItemId, loadDurationItemId2, loadDurationItemId3, loadDurationItemId4, loadDurationItemId5, loadDurationItemId6, loadDurationItemId7, loadDurationItemId8, loadDurationItemId9, loadDurationItemId10, loadDurationItemId11, loadDurationItemId12, loadDurationItemId13, loadDurationItemId14, loadDurationItemId15, loadDurationItemId16, loadDurationItemId17, loadDurationItemId18, loadDurationItemId19, loadDurationItemId20, loadDurationItemId21, loadDurationItemId22, loadDurationItemId23};
        $VALUES = loadDurationItemIdArr;
        $ENTRIES = EnumEntriesKt.enumEntries(loadDurationItemIdArr);
    }

    public static LoadDurationItemId valueOf(String str) {
        return (LoadDurationItemId) Enum.valueOf(LoadDurationItemId.class, str);
    }

    public LoadDurationItemId(String str, int i, String str2) {
        this.value = str2;
    }
}
