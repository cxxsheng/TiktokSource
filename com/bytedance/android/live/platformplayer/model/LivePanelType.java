package com.bytedance.android.live.platformplayer.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class LivePanelType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LivePanelType[] $VALUES;
    public final String identifier;
    public static final LivePanelType UN_KNOW = new LivePanelType("UN_KNOW", 0, "un_know");
    public static final LivePanelType AUDIENCE_LIST = new LivePanelType("AUDIENCE_LIST", 1, "audience_list");
    public static final LivePanelType HOUR_RANK_LIST = new LivePanelType("HOUR_RANK_LIST", 2, "hour_ranklist");
    public static final LivePanelType TOOL_BAR_MORE = new LivePanelType("TOOL_BAR_MORE", 3, "live_more_tools_panel");
    public static final LivePanelType GIFT = new LivePanelType("GIFT", 4, "live_send_gift_panel");
    public static final LivePanelType PERSONAL_PROFILE = new LivePanelType("PERSONAL_PROFILE", 5, "live_user_card_panel");
    public static final LivePanelType INPUT = new LivePanelType("INPUT", 6, "live_comment_board");
    public static final LivePanelType SHOPPING_CAT = new LivePanelType("SHOPPING_CAT", 7, "live_goods_list");
    public static final LivePanelType SHOPPING_CARD = new LivePanelType("SHOPPING_CARD", 8, "live_explain_card");
    public static final LivePanelType SHOPPING_RANK_LIST = new LivePanelType("SHOPPING_RANK_LIST", 9, "shopping_rank_list");
    public static final LivePanelType OLD_LONG_PRESS = new LivePanelType("OLD_LONG_PRESS", 10, "long_press");
    public static final LivePanelType RECOGNITION_CONTAINER = new LivePanelType("RECOGNITION_CONTAINER", 11, "live_recognition_container");
    public static final LivePanelType LOCAL_LIFE_LIST = new LivePanelType("LOCAL_LIFE_LIST", 12, "local_life_list");
    public static final LivePanelType GAME_DETAIL = new LivePanelType("GAME_DETAIL", 13, "game_detail");
    public static final LivePanelType LOTTERY = new LivePanelType("LOTTERY", 14, "lottery");
    public static final LivePanelType PREDICTOR = new LivePanelType("PREDICTOR", 15, "predictor");

    public static final /* synthetic */ LivePanelType[] $values() {
        return new LivePanelType[]{UN_KNOW, AUDIENCE_LIST, HOUR_RANK_LIST, TOOL_BAR_MORE, GIFT, PERSONAL_PROFILE, INPUT, SHOPPING_CAT, SHOPPING_CARD, SHOPPING_RANK_LIST, OLD_LONG_PRESS, RECOGNITION_CONTAINER, LOCAL_LIFE_LIST, GAME_DETAIL, LOTTERY, PREDICTOR};
    }

    public static EnumEntries<LivePanelType> getEntries() {
        return $ENTRIES;
    }

    public final String getIdentifier() {
        return this.identifier;
    }

    public static LivePanelType[] values() {
        return (LivePanelType[]) $VALUES.clone();
    }

    static {
        LivePanelType[] livePanelTypeArr$values = $values();
        $VALUES = livePanelTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(livePanelTypeArr$values);
    }

    public static LivePanelType valueOf(String str) {
        return (LivePanelType) Enum.valueOf(LivePanelType.class, str);
    }

    public LivePanelType(String str, int i, String str2) {
        this.identifier = str2;
    }
}
