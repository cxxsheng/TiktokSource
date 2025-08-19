package com.bytedance.android.live.liveinteract.plantform.dynamic;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class DynamicUpdateType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DynamicUpdateType[] $VALUES;
    public static final DynamicUpdateType ADVENTURE_EFFECT_CHANGE;
    public static final DynamicUpdateType ANIM;
    public static final DynamicUpdateType APPLY;
    public static final DynamicUpdateType APPLY_FAST_MATCH;
    public static final DynamicUpdateType APPLY_PAID_PRIORITY;
    public static final DynamicUpdateType AUDIENCE_APPLY_PANEL_LIFE_CYCLE;
    public static final DynamicUpdateType AUDIOCHAT_STAGE;
    public static final DynamicUpdateType AUDIO_ASR;
    public static final DynamicUpdateType AVATAR;
    public static final DynamicUpdateType BARRAGE_GAME;
    public static final DynamicUpdateType CHECK_PERMISSION;
    public static final DynamicUpdateType CHORUS;
    public static final DynamicUpdateType COMMON_SET_DATA;
    public static final DynamicUpdateType EDIT_MIC_POSITION;
    public static final DynamicUpdateType EFFECT;
    public static final DynamicUpdateType FAST_MATCH;
    public static final DynamicUpdateType FAST_MATCH_JUMP;
    public static final DynamicUpdateType GET_CLIENT_SETTINGS;
    public static final DynamicUpdateType GUEST_BATTLE;
    public static final DynamicUpdateType GUEST_LINK;
    public static final DynamicUpdateType ICON_MOVE;
    public static final DynamicUpdateType INTERACT_PANEL_CLICK;
    public static final DynamicUpdateType ITEM_LOAD_DURATION;
    public static final DynamicUpdateType KARAOKE;
    public static final DynamicUpdateType LAYER_ELEMENT;
    public static final DynamicUpdateType LINKMIC_SETTING_UPDATE;
    public static final DynamicUpdateType LINK_SERVICE;
    public static final DynamicUpdateType LOAD;
    public static final DynamicUpdateType LOG;
    public static final DynamicUpdateType LYNX_EFFECT;
    public static final DynamicUpdateType MULTI_LINK_PANEL_LIFE_CYCLE;
    public static final DynamicUpdateType NONE;
    public static final DynamicUpdateType OPEN_BEAUTY_PANEL;
    public static final DynamicUpdateType OPEN_CONTRIBUTION_LIST_PANEL;
    public static final DynamicUpdateType OPEN_EMOJI_PANEL;
    public static final DynamicUpdateType OPEN_SETTING_DIALOG;
    public static final DynamicUpdateType PERF_STRATEGY;
    public static final DynamicUpdateType PLAYMODE;
    public static final DynamicUpdateType PREPARE_APPLY;
    public static final DynamicUpdateType PROFIT_EGG;
    public static final DynamicUpdateType RELOAD_LAYOUT;
    public static final DynamicUpdateType REQUEST_ANIMATE_QUEUE;
    public static final DynamicUpdateType ROOM_BATTLE;
    public static final DynamicUpdateType SEAT;
    public static final DynamicUpdateType SEAT_ANIMATE;
    public static final DynamicUpdateType SEAT_CLICK;
    public static final DynamicUpdateType SELECT_MULTI_LINK_MODE;
    public static final DynamicUpdateType SELECT_MULTI_LINK_MODE_VIDEO;
    public static final DynamicUpdateType SETTING_PANEL_CLICK;
    public static final DynamicUpdateType SET_DATA;
    public static final DynamicUpdateType SET_DYNAMIC_UI_FEATURES;
    public static final DynamicUpdateType SNAPSHOT;
    public static final DynamicUpdateType SUBTITLE;
    public static final DynamicUpdateType SWITCH_LAYOUT;
    public static final DynamicUpdateType SWITCH_SCENE;
    public static final DynamicUpdateType TEAM_FIGHT;
    public static final DynamicUpdateType UNLOAD;
    public static final DynamicUpdateType UPDATE_ENLARGE_STATUS;
    public static final DynamicUpdateType UPDATE_LAYOUT_CONFIG;
    public static final DynamicUpdateType UPDATE_SEATLIST_OFFSET;
    public static final DynamicUpdateType UPDATE_TRACKER;
    public static final DynamicUpdateType UPDATE_WAITING_LIST_DATA;

    public static EnumEntries<DynamicUpdateType> getEntries() {
        return $ENTRIES;
    }

    public static DynamicUpdateType[] values() {
        return (DynamicUpdateType[]) $VALUES.clone();
    }

    static {
        DynamicUpdateType dynamicUpdateType = new DynamicUpdateType("NONE", 0);
        NONE = dynamicUpdateType;
        DynamicUpdateType dynamicUpdateType2 = new DynamicUpdateType("LOAD", 1);
        LOAD = dynamicUpdateType2;
        DynamicUpdateType dynamicUpdateType3 = new DynamicUpdateType("UNLOAD", 2);
        UNLOAD = dynamicUpdateType3;
        DynamicUpdateType dynamicUpdateType4 = new DynamicUpdateType("LAYER_ELEMENT", 3);
        LAYER_ELEMENT = dynamicUpdateType4;
        DynamicUpdateType dynamicUpdateType5 = new DynamicUpdateType("SEAT", 4);
        SEAT = dynamicUpdateType5;
        DynamicUpdateType dynamicUpdateType6 = new DynamicUpdateType("SEAT_ANIMATE", 5);
        SEAT_ANIMATE = dynamicUpdateType6;
        DynamicUpdateType dynamicUpdateType7 = new DynamicUpdateType("REQUEST_ANIMATE_QUEUE", 6);
        REQUEST_ANIMATE_QUEUE = dynamicUpdateType7;
        DynamicUpdateType dynamicUpdateType8 = new DynamicUpdateType("OPEN_EMOJI_PANEL", 7);
        OPEN_EMOJI_PANEL = dynamicUpdateType8;
        DynamicUpdateType dynamicUpdateType9 = new DynamicUpdateType("ANIM", 8);
        ANIM = dynamicUpdateType9;
        DynamicUpdateType dynamicUpdateType10 = new DynamicUpdateType("SET_DATA", 9);
        SET_DATA = dynamicUpdateType10;
        DynamicUpdateType dynamicUpdateType11 = new DynamicUpdateType("COMMON_SET_DATA", 10);
        COMMON_SET_DATA = dynamicUpdateType11;
        DynamicUpdateType dynamicUpdateType12 = new DynamicUpdateType("EFFECT", 11);
        EFFECT = dynamicUpdateType12;
        DynamicUpdateType dynamicUpdateType13 = new DynamicUpdateType("PLAYMODE", 12);
        PLAYMODE = dynamicUpdateType13;
        DynamicUpdateType dynamicUpdateType14 = new DynamicUpdateType("LOG", 13);
        LOG = dynamicUpdateType14;
        DynamicUpdateType dynamicUpdateType15 = new DynamicUpdateType("SNAPSHOT", 14);
        SNAPSHOT = dynamicUpdateType15;
        DynamicUpdateType dynamicUpdateType16 = new DynamicUpdateType("CHECK_PERMISSION", 15);
        CHECK_PERMISSION = dynamicUpdateType16;
        DynamicUpdateType dynamicUpdateType17 = new DynamicUpdateType("ADVENTURE_EFFECT_CHANGE", 16);
        ADVENTURE_EFFECT_CHANGE = dynamicUpdateType17;
        DynamicUpdateType dynamicUpdateType18 = new DynamicUpdateType("GUEST_LINK", 17);
        GUEST_LINK = dynamicUpdateType18;
        DynamicUpdateType dynamicUpdateType19 = new DynamicUpdateType("LINK_SERVICE", 18);
        LINK_SERVICE = dynamicUpdateType19;
        DynamicUpdateType dynamicUpdateType20 = new DynamicUpdateType("SETTING_PANEL_CLICK", 19);
        SETTING_PANEL_CLICK = dynamicUpdateType20;
        DynamicUpdateType dynamicUpdateType21 = new DynamicUpdateType("LINKMIC_SETTING_UPDATE", 20);
        LINKMIC_SETTING_UPDATE = dynamicUpdateType21;
        DynamicUpdateType dynamicUpdateType22 = new DynamicUpdateType("GET_CLIENT_SETTINGS", 21);
        GET_CLIENT_SETTINGS = dynamicUpdateType22;
        DynamicUpdateType dynamicUpdateType23 = new DynamicUpdateType("SWITCH_LAYOUT", 22);
        SWITCH_LAYOUT = dynamicUpdateType23;
        DynamicUpdateType dynamicUpdateType24 = new DynamicUpdateType("INTERACT_PANEL_CLICK", 23);
        INTERACT_PANEL_CLICK = dynamicUpdateType24;
        DynamicUpdateType dynamicUpdateType25 = new DynamicUpdateType("EDIT_MIC_POSITION", 24);
        EDIT_MIC_POSITION = dynamicUpdateType25;
        DynamicUpdateType dynamicUpdateType26 = new DynamicUpdateType("FAST_MATCH", 25);
        FAST_MATCH = dynamicUpdateType26;
        DynamicUpdateType dynamicUpdateType27 = new DynamicUpdateType("OPEN_BEAUTY_PANEL", 26);
        OPEN_BEAUTY_PANEL = dynamicUpdateType27;
        DynamicUpdateType dynamicUpdateType28 = new DynamicUpdateType("UPDATE_ENLARGE_STATUS", 27);
        UPDATE_ENLARGE_STATUS = dynamicUpdateType28;
        DynamicUpdateType dynamicUpdateType29 = new DynamicUpdateType("OPEN_CONTRIBUTION_LIST_PANEL", 28);
        OPEN_CONTRIBUTION_LIST_PANEL = dynamicUpdateType29;
        DynamicUpdateType dynamicUpdateType30 = new DynamicUpdateType("ICON_MOVE", 29);
        ICON_MOVE = dynamicUpdateType30;
        DynamicUpdateType dynamicUpdateType31 = new DynamicUpdateType("UPDATE_TRACKER", 30);
        UPDATE_TRACKER = dynamicUpdateType31;
        DynamicUpdateType dynamicUpdateType32 = new DynamicUpdateType("UPDATE_LAYOUT_CONFIG", 31);
        UPDATE_LAYOUT_CONFIG = dynamicUpdateType32;
        DynamicUpdateType dynamicUpdateType33 = new DynamicUpdateType("UPDATE_SEATLIST_OFFSET", 32);
        UPDATE_SEATLIST_OFFSET = dynamicUpdateType33;
        DynamicUpdateType dynamicUpdateType34 = new DynamicUpdateType("RELOAD_LAYOUT", 33);
        RELOAD_LAYOUT = dynamicUpdateType34;
        DynamicUpdateType dynamicUpdateType35 = new DynamicUpdateType("PROFIT_EGG", 34);
        PROFIT_EGG = dynamicUpdateType35;
        DynamicUpdateType dynamicUpdateType36 = new DynamicUpdateType("ROOM_BATTLE", 35);
        ROOM_BATTLE = dynamicUpdateType36;
        DynamicUpdateType dynamicUpdateType37 = new DynamicUpdateType("TEAM_FIGHT", 36);
        TEAM_FIGHT = dynamicUpdateType37;
        DynamicUpdateType dynamicUpdateType38 = new DynamicUpdateType("LYNX_EFFECT", 37);
        LYNX_EFFECT = dynamicUpdateType38;
        DynamicUpdateType dynamicUpdateType39 = new DynamicUpdateType("ITEM_LOAD_DURATION", 38);
        ITEM_LOAD_DURATION = dynamicUpdateType39;
        DynamicUpdateType dynamicUpdateType40 = new DynamicUpdateType("AUDIOCHAT_STAGE", 39);
        AUDIOCHAT_STAGE = dynamicUpdateType40;
        DynamicUpdateType dynamicUpdateType41 = new DynamicUpdateType("SUBTITLE", 40);
        SUBTITLE = dynamicUpdateType41;
        DynamicUpdateType dynamicUpdateType42 = new DynamicUpdateType("AVATAR", 41);
        AVATAR = dynamicUpdateType42;
        DynamicUpdateType dynamicUpdateType43 = new DynamicUpdateType("SEAT_CLICK", 42);
        SEAT_CLICK = dynamicUpdateType43;
        DynamicUpdateType dynamicUpdateType44 = new DynamicUpdateType("APPLY", 43);
        APPLY = dynamicUpdateType44;
        DynamicUpdateType dynamicUpdateType45 = new DynamicUpdateType("APPLY_FAST_MATCH", 44);
        APPLY_FAST_MATCH = dynamicUpdateType45;
        DynamicUpdateType dynamicUpdateType46 = new DynamicUpdateType("APPLY_PAID_PRIORITY", 45);
        APPLY_PAID_PRIORITY = dynamicUpdateType46;
        DynamicUpdateType dynamicUpdateType47 = new DynamicUpdateType("FAST_MATCH_JUMP", 46);
        FAST_MATCH_JUMP = dynamicUpdateType47;
        DynamicUpdateType dynamicUpdateType48 = new DynamicUpdateType("UPDATE_WAITING_LIST_DATA", 47);
        UPDATE_WAITING_LIST_DATA = dynamicUpdateType48;
        DynamicUpdateType dynamicUpdateType49 = new DynamicUpdateType("OPEN_SETTING_DIALOG", 48);
        OPEN_SETTING_DIALOG = dynamicUpdateType49;
        DynamicUpdateType dynamicUpdateType50 = new DynamicUpdateType("AUDIENCE_APPLY_PANEL_LIFE_CYCLE", 49);
        AUDIENCE_APPLY_PANEL_LIFE_CYCLE = dynamicUpdateType50;
        DynamicUpdateType dynamicUpdateType51 = new DynamicUpdateType("BARRAGE_GAME", 50);
        BARRAGE_GAME = dynamicUpdateType51;
        DynamicUpdateType dynamicUpdateType52 = new DynamicUpdateType("SELECT_MULTI_LINK_MODE", 51);
        SELECT_MULTI_LINK_MODE = dynamicUpdateType52;
        DynamicUpdateType dynamicUpdateType53 = new DynamicUpdateType("PREPARE_APPLY", 52);
        PREPARE_APPLY = dynamicUpdateType53;
        DynamicUpdateType dynamicUpdateType54 = new DynamicUpdateType("SELECT_MULTI_LINK_MODE_VIDEO", 53);
        SELECT_MULTI_LINK_MODE_VIDEO = dynamicUpdateType54;
        DynamicUpdateType dynamicUpdateType55 = new DynamicUpdateType("GUEST_BATTLE", 54);
        GUEST_BATTLE = dynamicUpdateType55;
        DynamicUpdateType dynamicUpdateType56 = new DynamicUpdateType("SWITCH_SCENE", 55);
        SWITCH_SCENE = dynamicUpdateType56;
        DynamicUpdateType dynamicUpdateType57 = new DynamicUpdateType("CHORUS", 56);
        CHORUS = dynamicUpdateType57;
        DynamicUpdateType dynamicUpdateType58 = new DynamicUpdateType("KARAOKE", 57);
        KARAOKE = dynamicUpdateType58;
        DynamicUpdateType dynamicUpdateType59 = new DynamicUpdateType("MULTI_LINK_PANEL_LIFE_CYCLE", 58);
        MULTI_LINK_PANEL_LIFE_CYCLE = dynamicUpdateType59;
        DynamicUpdateType dynamicUpdateType60 = new DynamicUpdateType("AUDIO_ASR", 59);
        AUDIO_ASR = dynamicUpdateType60;
        DynamicUpdateType dynamicUpdateType61 = new DynamicUpdateType("PERF_STRATEGY", 60);
        PERF_STRATEGY = dynamicUpdateType61;
        DynamicUpdateType dynamicUpdateType62 = new DynamicUpdateType("SET_DYNAMIC_UI_FEATURES", 61);
        SET_DYNAMIC_UI_FEATURES = dynamicUpdateType62;
        DynamicUpdateType[] dynamicUpdateTypeArr = {dynamicUpdateType, dynamicUpdateType2, dynamicUpdateType3, dynamicUpdateType4, dynamicUpdateType5, dynamicUpdateType6, dynamicUpdateType7, dynamicUpdateType8, dynamicUpdateType9, dynamicUpdateType10, dynamicUpdateType11, dynamicUpdateType12, dynamicUpdateType13, dynamicUpdateType14, dynamicUpdateType15, dynamicUpdateType16, dynamicUpdateType17, dynamicUpdateType18, dynamicUpdateType19, dynamicUpdateType20, dynamicUpdateType21, dynamicUpdateType22, dynamicUpdateType23, dynamicUpdateType24, dynamicUpdateType25, dynamicUpdateType26, dynamicUpdateType27, dynamicUpdateType28, dynamicUpdateType29, dynamicUpdateType30, dynamicUpdateType31, dynamicUpdateType32, dynamicUpdateType33, dynamicUpdateType34, dynamicUpdateType35, dynamicUpdateType36, dynamicUpdateType37, dynamicUpdateType38, dynamicUpdateType39, dynamicUpdateType40, dynamicUpdateType41, dynamicUpdateType42, dynamicUpdateType43, dynamicUpdateType44, dynamicUpdateType45, dynamicUpdateType46, dynamicUpdateType47, dynamicUpdateType48, dynamicUpdateType49, dynamicUpdateType50, dynamicUpdateType51, dynamicUpdateType52, dynamicUpdateType53, dynamicUpdateType54, dynamicUpdateType55, dynamicUpdateType56, dynamicUpdateType57, dynamicUpdateType58, dynamicUpdateType59, dynamicUpdateType60, dynamicUpdateType61, dynamicUpdateType62};
        $VALUES = dynamicUpdateTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dynamicUpdateTypeArr);
    }

    public static DynamicUpdateType valueOf(String str) {
        return (DynamicUpdateType) Enum.valueOf(DynamicUpdateType.class, str);
    }

    public DynamicUpdateType(String str, int i) {
    }
}
