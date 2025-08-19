package com.bytedance.android.livesdk.config;

import X.C1GTS;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* loaded from: classes48.dex */
public class GuestBattleWebpResource {

    @SerializedName("start_animation")
    public String LIZ = "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/guest_battle_start.webp";

    @SerializedName("end_animation")
    public String LIZIZ = "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/guest_battle_end.webp";

    @SerializedName("small_crown_animation")
    public String LIZJ = "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/guest_battle_small_crown.webp";

    @SerializedName("small_poop_animation")
    public String LIZLLL = "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-ios-ackage/live_guest_battle_loser_appear_anim.webp";

    @SerializedName("big_crown_animation")
    public String LJ = "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/guest_battle_big_crown.webp";

    @SerializedName("big_poop_animation")
    public String LJFF = "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-ios-ackage/live_guest_battle_loser_last_minute_anim.webp";

    @SerializedName("seat_crown_animation")
    public String LJI = "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/guest_battle_seat_crown.webp";

    @SerializedName("seat_heart_break_animation")
    public String LJII = "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_guest_battle_broken_heart.webp";

    @SerializedName("voice_chat_background")
    public String LJIIIIZZ = "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/guest_battle_voicechat_background.png";

    @SerializedName("video_talk_background")
    public String LJIIIZ = "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/guest_battle_videotalk_background.png";

    @SerializedName("loki_sticker_id_map")
    public Map<String, String> LJIIJ;

    public static String endAnimationUrl() {
        return C1GTS.LIZ.getValue().LIZIZ;
    }

    public static String startAnimationUrl() {
        return C1GTS.LIZ.getValue().LIZ;
    }

    public static String voiceChatBackground() {
        return C1GTS.LIZ.getValue().LJIIIIZZ;
    }
}
