package X;

import com.byted.mgl.merge.local.BuildConfig;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0CBN, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CBN {
    public static final Map<String, Integer> LIZ;

    static {
        HashMap map = new HashMap();
        LIZ = map;
        map.put("rtc_turn_on", 10001);
        map.put("rtc_turn_on_success", Integer.valueOf(BuildConfig.VERSION_CODE));
        map.put("rtc_turn_on_failed", 10003);
        map.put("rtc_turn_off", 10004);
        map.put("rtc_turn_off_success", 10005);
        map.put("rtc_turn_off_failed", 10006);
        map.put("rtc_first_frame", 10007);
        map.put("rtc_user_leave", 10008);
        map.put("rtc_user_join", 10009);
        map.put("rtc_on_error", 10010);
        map.put("rtc_mix_stream", 10011);
        map.put("rtc_mix_sei", 10012);
        map.put("rtc_mute_other", 10013);
        map.put("rtc_switch_audio", 10014);
        map.put("rtc_first_audio_frame", 10015);
        map.put("rtc_mute_allremote", 10016);
        map.put("rtc_mute_audio", 10017);
        map.put("rtc_unmute_audio", 10018);
        map.put("sei_too_long", 10019);
        map.put("rtc_start_time_out", 10020);
        map.put("rtc_stop_time_out", 10021);
        map.put("join_channel_success", 20001);
        map.put("join_channel_failed", 20002);
        map.put("leave_channel_success", 20003);
        map.put("leave_channel_failed", 20004);
        map.put("finish_link_mic_success", 20005);
        map.put("finish_link_mic_failed", 20006);
        map.put("start_link_mic_success", 20007);
        map.put("start_link_mic_failed", 20008);
        map.put("guest_reply_success", 20007);
        map.put("guest_reply_failed", 20008);
        map.put("guest_apply_success", 20009);
        map.put("guest_apply_failed", 20010);
        map.put("guest_receive_kickout_msg", 2011);
        map.put("guest_receive_permit_msg", 20012);
        map.put("guest_receive_invite_msg", 20013);
        map.put("kickout_audience_success", 20014);
        map.put("kickout_audience_failed", 20015);
        map.put("silence_audience_success", 20016);
        map.put("silence_audience_failed", 20017);
        map.put("unsilence_audience_success", 20018);
        map.put("unsilence_audience_failed", 20019);
        map.put("permit_audience_success", 20020);
        map.put("permit_audience_failed", 20021);
        map.put("invite_audience_success", 20022);
        map.put("invite_audience_failed", 20023);
        map.put("anchor_receive_auto_join_msg", 20024);
        map.put("anchor_receive_reply_msg", 20025);
        map.put("anchor_receive_admin_agree_msg", 20026);
        map.put("anchor_continue_room_linkmic", 20027);
        map.put("pk_first_frame_log_time_error", 20028);
        map.put("self_mute_state_error", 20029);
        map.put("self_not_on_seat", 20030);
        map.put("kickout_when_rtc_user_lost", 20031);
        map.put("on_pause_mute_error", 20032);
        map.put("self_silence_but_unmute", 20033);
        map.put("reset_mute_when_list_silence", 20034);
        map.put("reset_mute_when_list_silence_failed", 20035);
        map.put("rtc_switch_audio_mute", 20036);
        map.put("rtc_switch_audio_unmute", 20037);
        map.put("rtc_mute_allremote_audio", 20038);
        map.put("rtc_unmute_allremote_audio", 20039);
        map.put("audience_link_settings_error", 20040);
        map.put("live_core_single_view", 20041);
        map.put("video_state_conflict", 20042);
    }

    public static int LIZ(int i, String str, boolean z) {
        int i2;
        Map<String, Integer> map = LIZ;
        if (((HashMap) map).containsKey(str)) {
            int iIntValue = ((Integer) ((HashMap) map).get(str)).intValue() + (i * 100000);
            if (z) {
                i2 = 1000000;
            } else {
                i2 = 2000000;
            }
            return iIntValue + i2;
        }
        return 0;
    }
}
