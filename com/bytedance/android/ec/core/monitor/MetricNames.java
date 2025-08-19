package com.bytedance.android.ec.core.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class MetricNames {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MetricNames[] $VALUES;
    public final String metricNames;
    public static final MetricNames DURATION = new MetricNames("DURATION", 0, "duration");
    public static final MetricNames HEADER_DURATION = new MetricNames("HEADER_DURATION", 1, "header_duration");
    public static final MetricNames INFO_DURATION = new MetricNames("INFO_DURATION", 2, "info_duration");
    public static final MetricNames PRELOAD_INFO_DURATION = new MetricNames("PRELOAD_INFO_DURATION", 3, "preload_info_duration");
    public static final MetricNames ZIP_DURATION = new MetricNames("ZIP_DURATION", 4, "zip_duration");
    public static final MetricNames TAB_DURATION = new MetricNames("TAB_DURATION", 5, "tab_duration");
    public static final MetricNames API_DURATION = new MetricNames("API_DURATION", 6, "api_duration");
    public static final MetricNames API_DURATION_2ND = new MetricNames("API_DURATION_2ND", 7, "api_duration_2nd");
    public static final MetricNames RENDER_DURATION = new MetricNames("RENDER_DURATION", 8, "render_duration");
    public static final MetricNames DEAL_DURATION = new MetricNames("DEAL_DURATION", 9, "deal_duration");
    public static final MetricNames POP_API_DURATION = new MetricNames("POP_API_DURATION", 10, "pop_api_duration");
    public static final MetricNames ENTER_ROOM_DURATION = new MetricNames("ENTER_ROOM_DURATION", 11, "enter_ec_room_duration");
    public static final MetricNames METRIC_CREATE_FRAGMENT_DURATION = new MetricNames("METRIC_CREATE_FRAGMENT_DURATION", 12, "create_fragment_duration");
    public static final MetricNames LIVE_PROMOTIONS_API_DURATION = new MetricNames("LIVE_PROMOTIONS_API_DURATION", 13, "live_promotions_api_duration");
    public static final MetricNames GET_API_DURATION = new MetricNames("GET_API_DURATION", 14, "get_api_duration");
    public static final MetricNames POP_CARD_ANIM_DELAY_DURATION = new MetricNames("POP_CARD_ANIM_DELAY_DURATION", 15, "anim_delay_duration");
    public static final MetricNames POP_CARD_ANIM_DURATION = new MetricNames("POP_CARD_ANIM_DURATION", 16, "anim_duration");
    public static final MetricNames POP_API_PURE_DURATION = new MetricNames("POP_API_PURE_DURATION", 17, "pop_api_pure_duration");
    public static final MetricNames POP_CARD_VISIBLE_DURATION = new MetricNames("POP_CARD_VISIBLE_DURATION", 18, "card_visible_duration");
    public static final MetricNames POP_CARD_MAIN_IMAGE_VISIBLE_DURATION = new MetricNames("POP_CARD_MAIN_IMAGE_VISIBLE_DURATION", 19, "main_image_visible_duration");
    public static final MetricNames FIRST_FRAME_TIME = new MetricNames("FIRST_FRAME_TIME", 20, "first_frame_time");
    public static final MetricNames HEADER_RENDER_DURATION = new MetricNames("HEADER_RENDER_DURATION", 21, "header_render_duration");
    public static final MetricNames ECOM_DRAWER_API_DURATION = new MetricNames("ECOM_DRAWER_API_DURATION", 22, "ecom_drawer_api_duration");
    public static final MetricNames ECOM_DRAWER_API_PURE_DURATION = new MetricNames("ECOM_DRAWER_API_PURE_DURATION", 23, "ecom_drawer_api_pure_duration");
    public static final MetricNames ECOM_DRAWER_LOAD_API_DURATION = new MetricNames("ECOM_DRAWER_LOAD_API_DURATION", 24, "ecom_drawer_load_api_duration");
    public static final MetricNames ECOM_DRAWER_LOAD_API_PURE_DURATION = new MetricNames("ECOM_DRAWER_LOAD_API_PURE_DURATION", 25, "ecom_drawer_load_api_pure_duration");
    public static final MetricNames LIVE_CART_REAL_SHOW_DURATION = new MetricNames("LIVE_CART_REAL_SHOW_DURATION", 26, "real_duration");
    public static final MetricNames LIVE_CART_NEXT_FRAME_SHOW_DURATION = new MetricNames("LIVE_CART_NEXT_FRAME_SHOW_DURATION", 27, "next_frame_duration");
    public static final MetricNames LIVE_CART_REAL_RENDER_DURATION = new MetricNames("LIVE_CART_REAL_RENDER_DURATION", 28, "real_render_duration");
    public static final MetricNames LIVE_CART_NEXT_FRAME_RENDER_DURATION = new MetricNames("LIVE_CART_NEXT_FRAME_RENDER_DURATION", 29, "next_frame_render_duration");
    public static final MetricNames LIVE_ENTER_ROOM_API_DURATION = new MetricNames("LIVE_ENTER_ROOM_API_DURATION", 30, "enter_room_api_duration");
    public static final MetricNames LIVE_PLAY_ENTER_SUCCEED = new MetricNames("LIVE_PLAY_ENTER_SUCCEED", 31, "play_enter_succeed");
    public static final MetricNames LIVE_PLAY_PART_SHOW_INTERACTION = new MetricNames("LIVE_PLAY_PART_SHOW_INTERACTION", 32, "play_part_show_interaction");
    public static final MetricNames LIVE_PLAY_SHOW_INTERACTION = new MetricNames("LIVE_PLAY_SHOW_INTERACTION", 33, "play_show_interaction");
    public static final MetricNames LIVE_INTERACTION_CREATE = new MetricNames("LIVE_INTERACTION_CREATE", 34, "interaction_create");
    public static final MetricNames LIVE_INTERACTION_ACTIVITY_CREATE = new MetricNames("LIVE_INTERACTION_ACTIVITY_CREATE", 35, "interaction_activity_create");
    public static final MetricNames LIVE_INTERACTION_ENTER_ROOM = new MetricNames("LIVE_INTERACTION_ENTER_ROOM", 36, "interaction_enter_room");
    public static final MetricNames LIVE_INTERACTION_RESUME = new MetricNames("LIVE_INTERACTION_RESUME", 37, "interaction_resume");
    public static final MetricNames LIVE_TOOLBAR_WIDGET_LOAD = new MetricNames("LIVE_TOOLBAR_WIDGET_LOAD", 38, "toolbar_widget_load");
    public static final MetricNames LIVE_TOOLBAR_MANAGER_ROOM_ENTER = new MetricNames("LIVE_TOOLBAR_MANAGER_ROOM_ENTER", 39, "toolbar_manager_room_enter");

    public static final /* synthetic */ MetricNames[] $values() {
        return new MetricNames[]{DURATION, HEADER_DURATION, INFO_DURATION, PRELOAD_INFO_DURATION, ZIP_DURATION, TAB_DURATION, API_DURATION, API_DURATION_2ND, RENDER_DURATION, DEAL_DURATION, POP_API_DURATION, ENTER_ROOM_DURATION, METRIC_CREATE_FRAGMENT_DURATION, LIVE_PROMOTIONS_API_DURATION, GET_API_DURATION, POP_CARD_ANIM_DELAY_DURATION, POP_CARD_ANIM_DURATION, POP_API_PURE_DURATION, POP_CARD_VISIBLE_DURATION, POP_CARD_MAIN_IMAGE_VISIBLE_DURATION, FIRST_FRAME_TIME, HEADER_RENDER_DURATION, ECOM_DRAWER_API_DURATION, ECOM_DRAWER_API_PURE_DURATION, ECOM_DRAWER_LOAD_API_DURATION, ECOM_DRAWER_LOAD_API_PURE_DURATION, LIVE_CART_REAL_SHOW_DURATION, LIVE_CART_NEXT_FRAME_SHOW_DURATION, LIVE_CART_REAL_RENDER_DURATION, LIVE_CART_NEXT_FRAME_RENDER_DURATION, LIVE_ENTER_ROOM_API_DURATION, LIVE_PLAY_ENTER_SUCCEED, LIVE_PLAY_PART_SHOW_INTERACTION, LIVE_PLAY_SHOW_INTERACTION, LIVE_INTERACTION_CREATE, LIVE_INTERACTION_ACTIVITY_CREATE, LIVE_INTERACTION_ENTER_ROOM, LIVE_INTERACTION_RESUME, LIVE_TOOLBAR_WIDGET_LOAD, LIVE_TOOLBAR_MANAGER_ROOM_ENTER};
    }

    public static EnumEntries<MetricNames> getEntries() {
        return $ENTRIES;
    }

    public final String getMetricNames() {
        return this.metricNames;
    }

    public static MetricNames[] values() {
        return (MetricNames[]) $VALUES.clone();
    }

    static {
        MetricNames[] metricNamesArr$values = $values();
        $VALUES = metricNamesArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(metricNamesArr$values);
    }

    public static MetricNames valueOf(String str) {
        return (MetricNames) Enum.valueOf(MetricNames.class, str);
    }

    public MetricNames(String str, int i, String str2) {
        this.metricNames = str2;
    }
}
