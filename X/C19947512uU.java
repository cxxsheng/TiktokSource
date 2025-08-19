package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.12uU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19947512uU {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("event_list")
    public List<String> LIZIZ;

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        List<String> list = this.LIZIZ;
        if (list == null) {
            return CollectionsKt__CollectionsKt.arrayListOf("app_launch", "app_background", "app_enter_background", "app_back_quit", "play_prepare", "play_first_frame", "play_call_playtime", "play_pause", "play_resume", "play_stop", "play_finish_first", "homepage_resume", "homepage_stop", "enter_comment_board", "enter_personal_detail", "live_cart_tag_click_entrance", "live_cart_tag_show_entrance", "live_popup_card_click_entrance", "live_popup_card_show_entrance", "live_ecom_play_begin", "live_ecom_play_end", "hot_downgrade_event", "feed_preload_finish");
        }
        return list;
    }
}
