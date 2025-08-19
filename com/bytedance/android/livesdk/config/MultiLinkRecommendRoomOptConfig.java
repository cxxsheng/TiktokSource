package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes52.dex */
public final class MultiLinkRecommendRoomOptConfig {

    @SerializedName("be_invited_dialog_opt")
    public boolean LIZ;

    @SerializedName("fast_match_opt")
    public boolean LIZLLL;

    @SerializedName("apply_waiting_dialog_lynx_opt")
    public boolean LJ;

    @SerializedName("event_info_use_fixed_text_config")
    public boolean LIZIZ = true;

    @SerializedName("waiting_list_item_tag_fade")
    public boolean LIZJ = true;

    @SerializedName("apply_waiting_dialog_schema")
    public String LJFF = "sslocal://webcast_lynxview?type=popup&gravity=bottom&height=444&url=https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/linkmic_recommend_room_douyin/pages/apply_waiting_dialog/template.js&enable_latch=1&business_type=livelinkmic&business_group=livelinkmic&initialProps=%5B%22current_user%22%2C%22current_room%22%2C%22linkmic%22%5D";

    @SerializedName("fast_match_recommend_room_schema")
    public String LJI = "sslocal://webcast_lynxview?type=popup&rate_height=484&gravity=bottom&web_bg_color=%23ffffffff&radius=12&url=https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/linkmic_recommend_room_douyin/pages/fast_match_recommend_room_list_panel/template.js&enable_latch=1&business_type=livelinkmic&business_group=livelinkmic&initialProps=%5B%22current_user%22%2C%22current_room%22%2C%22linkmic%22%5D";

    @SerializedName("apply_waiting_dialog_show_recommend_room_apply_count")
    public int LJII = 3;

    @SerializedName("lynx_apply_waiting_dialog_lifecycle_opt")
    public boolean LJIIIIZZ = true;

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public final boolean getApplyWaitingDialogLynxOpt() {
        return this.LJ;
    }

    public final String getApplyWaitingDialogSchema() {
        return this.LJFF;
    }

    public final int getApplyWaitingDialogShowRecommendRoomApplyCount() {
        return this.LJII;
    }

    public final boolean getFastMatchRecommendRoomOpt() {
        return this.LIZLLL;
    }

    public final String getFastMatchRecommendRoomSchema() {
        return this.LJI;
    }

    public final boolean getLynxApplyWaitingDialogLifecycleOpt() {
        return this.LJIIIIZZ;
    }
}
