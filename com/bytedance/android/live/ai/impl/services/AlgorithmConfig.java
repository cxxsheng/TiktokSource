package com.bytedance.android.live.ai.impl.services;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes16.dex */
public final class AlgorithmConfig {
    public static final AlgorithmConfig INSTANCE = new AlgorithmConfig();

    public final List<String> getPackageList() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"aweme_live_super_resolution", "aweme_live_game_predict", "live_game_detail_preload", "aweme_live_resolution", "aweme_live_quit_predict", "aweme_live_drawer_predict_6", "aweme_live_preview_wormhole_preload_predict", "live_gift_panel_rerank", "live_gift_list_preload", "live_gift_resource_preload", "aweme_live_asr", "aweme_live_skylight_preload", "aweme_live_feature_manager", "live_security_feature", "aweme_live_preview_auto_enter", "aweme_live_inner_first_room_exit", "aweme_live_head_preload", "aweme_live_profile_card_preload", "live_game_push", "aweme_live_preview_show_score_predict", "incentive_interface_preloading", "liveai_nlp", "live_anomaly_detection", "live_charge_preorder", "live_sheild_incentive_panel", "incentive_feedback_management", "awe_enter_plus_purpose"});
    }
}
