package X;

import android.text.TextUtils;
import android.util.SparseArray;
import com.bytedance.android.livesdk.chatroom.replay_api.service.out.ICameraSwitchTimeExternalService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0ZwL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C920020ZwL implements ICameraSwitchTimeExternalService, C07VH {
    public Map<String, String> a;
    public boolean b;
    public long c;
    public final SparseArray<C920050ZwO> d = new SparseArray<>();

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // com.bytedance.android.livesdk.chatroom.replay_api.service.out.ICameraSwitchTimeExternalService
    public final void startTrace() {
        this.b = false;
        this.d.clear();
        this.c = 0L;
        this.a = null;
        this.b = true;
        this.c = System.currentTimeMillis();
        LIZIZ(ICameraSwitchTimeExternalService.EventName.start_switch_stream);
    }

    @Override // com.bytedance.android.livesdk.chatroom.replay_api.service.out.ICameraSwitchTimeExternalService
    public final void LIZ() {
        if (!this.b) {
            return;
        }
        ICameraSwitchTimeExternalService.EventName eventName = ICameraSwitchTimeExternalService.EventName.start_switch_stream;
        long jLJFF = LJFF(eventName, ICameraSwitchTimeExternalService.EventName.playing);
        if (jLJFF < 0) {
            this.b = false;
            this.d.clear();
            this.c = 0L;
            this.a = null;
            this.b = false;
            return;
        }
        HashMap map = new HashMap();
        this.a = map;
        ICameraSwitchTimeExternalService.EventName eventName2 = ICameraSwitchTimeExternalService.EventName.start_pull_stream;
        map.put("duration_before_pull", String.valueOf(LJFF(eventName, eventName2)));
        ICameraSwitchTimeExternalService.EventName eventName3 = ICameraSwitchTimeExternalService.EventName.stream_start;
        map.put("duration_invoke", String.valueOf(LJFF(eventName2, eventName3)));
        ICameraSwitchTimeExternalService.EventName eventName4 = ICameraSwitchTimeExternalService.EventName.stream_first_frame_render_end;
        map.put("duration_stream_duration", String.valueOf(LJFF(eventName3, eventName4)));
        ICameraSwitchTimeExternalService.EventName eventName5 = ICameraSwitchTimeExternalService.EventName.stream_sdk_dns_analysis_end;
        map.put("duration_sdk_dns_analysis", String.valueOf(LJFF(eventName3, eventName5)));
        ICameraSwitchTimeExternalService.EventName eventName6 = ICameraSwitchTimeExternalService.EventName.stream_player_dns_analysis_end;
        map.put("duration_player_dns_analysis", String.valueOf(LJFF(eventName5, eventName6)));
        ICameraSwitchTimeExternalService.EventName eventName7 = ICameraSwitchTimeExternalService.EventName.stream_tcp_connect_end;
        map.put("duration_tcp_connect", String.valueOf(LJFF(eventName6, eventName7)));
        ICameraSwitchTimeExternalService.EventName eventName8 = ICameraSwitchTimeExternalService.EventName.stream_tcp_first_package_end;
        map.put("duration_tcp_first_package", String.valueOf(LJFF(eventName7, eventName8)));
        ICameraSwitchTimeExternalService.EventName eventName9 = ICameraSwitchTimeExternalService.EventName.stream_first_video_package_end;
        map.put("duration_first_video_package", String.valueOf(LJFF(eventName8, eventName9)));
        ICameraSwitchTimeExternalService.EventName eventName10 = ICameraSwitchTimeExternalService.EventName.stream_first_video_frame_decode_end;
        map.put("duration_first_video_decode", String.valueOf(LJFF(eventName9, eventName10)));
        map.put("duration_first_frame_render", String.valueOf(LJFF(eventName10, eventName4)));
        map.put("duration_callback", String.valueOf(LJFF(eventName4, ICameraSwitchTimeExternalService.EventName.first_frame)));
        Map<String, String> map2 = this.a;
        if (map2 == null) {
            this.b = false;
        } else {
            int size = this.d.size();
            for (int i = 0; i < size; i++) {
                C920050ZwO c920050ZwOValueAt = this.d.valueAt(i);
                if (c920050ZwOValueAt != null && !TextUtils.isEmpty(c920050ZwOValueAt.LIZ)) {
                    ((HashMap) map2).put(c920050ZwOValueAt.LIZ, String.valueOf(c920050ZwOValueAt.LIZIZ));
                }
            }
        }
        map.put("duration", String.valueOf(jLJFF));
        JSONObject playerStatsLog = AnonymousClass0701.LJIIJJI().getPlayerStatsLog();
        if (playerStatsLog != null) {
            map.put("stream_cdn_ip", playerStatsLog.optString("cdn_ip:"));
            map.put("stream_cdn_play_url", playerStatsLog.optString("url:"));
        }
        AnonymousClass0701.LJIIJJI().sendLog("livesdk_machine_change_duration", map, IRoom.class, new C274780Aj3());
        this.b = false;
        this.d.clear();
        this.c = 0L;
        this.a = null;
    }

    @Override // com.bytedance.android.livesdk.chatroom.replay_api.service.out.ICameraSwitchTimeExternalService
    public final void LIZIZ(ICameraSwitchTimeExternalService.EventName eventName) {
        if (eventName == null) {
            return;
        }
        LIZLLL(eventName, System.currentTimeMillis());
    }

    @Override // com.bytedance.android.livesdk.chatroom.replay_api.service.out.ICameraSwitchTimeExternalService
    public final void LIZJ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        LIZLLL(ICameraSwitchTimeExternalService.EventName.stream_start, jSONObject.optLong("start"));
        LIZLLL(ICameraSwitchTimeExternalService.EventName.stream_sdk_dns_analysis_end, jSONObject.optLong("sdk_dns_analysis_end"));
        LIZLLL(ICameraSwitchTimeExternalService.EventName.stream_prepare_block_end, jSONObject.optLong("prepare_block_end"));
        LIZLLL(ICameraSwitchTimeExternalService.EventName.stream_player_dns_analysis_end, jSONObject.optLong("player_dns_analysis_end"));
        LIZLLL(ICameraSwitchTimeExternalService.EventName.stream_tfo_fall_back_time, jSONObject.optLong("tfo_fall_back_time"));
        LIZLLL(ICameraSwitchTimeExternalService.EventName.stream_tcp_connect_end, jSONObject.optLong("tcp_connect_end"));
        LIZLLL(ICameraSwitchTimeExternalService.EventName.stream_tcp_first_package_end, jSONObject.optLong("tcp_first_package_end"));
        LIZLLL(ICameraSwitchTimeExternalService.EventName.stream_first_video_package_end, jSONObject.optLong("first_video_package_end"));
        LIZLLL(ICameraSwitchTimeExternalService.EventName.stream_first_audio_package_end, jSONObject.optLong("first_audio_package_end"));
        LIZLLL(ICameraSwitchTimeExternalService.EventName.stream_first_video_frame_decode_end, jSONObject.optLong("first_video_frame_decode_end"));
        LIZLLL(ICameraSwitchTimeExternalService.EventName.stream_first_audio_frame_decode_end, jSONObject.optLong("first_audio_frame_decode_end"));
        LIZLLL(ICameraSwitchTimeExternalService.EventName.stream_first_frame_from_player_core, jSONObject.optLong("first_frame_from_player_core"));
        LIZLLL(ICameraSwitchTimeExternalService.EventName.stream_first_frame_render_end, jSONObject.optLong("first_frame_render_end"));
        LIZLLL(ICameraSwitchTimeExternalService.EventName.stream_video_device_open_start, jSONObject.optLong("video_device_open_start"));
        LIZLLL(ICameraSwitchTimeExternalService.EventName.stream_video_device_open_end, jSONObject.optLong("video_device_open_end"));
        LIZLLL(ICameraSwitchTimeExternalService.EventName.stream_audio_device_open_start, jSONObject.optLong("audio_device_open_start"));
        LIZLLL(ICameraSwitchTimeExternalService.EventName.stream_audio_device_open_end, jSONObject.optLong("audio_device_open_end"));
        LIZLLL(ICameraSwitchTimeExternalService.EventName.stream_prepare_end, jSONObject.optLong("prepare_end"));
        LIZLLL(ICameraSwitchTimeExternalService.EventName.stream_set_surface_time, jSONObject.optLong("set_surface_time"));
        LIZLLL(ICameraSwitchTimeExternalService.EventName.stream_video_device_wait_start, jSONObject.optLong("video_device_wait_start"));
        LIZLLL(ICameraSwitchTimeExternalService.EventName.stream_video_device_wait_end, jSONObject.optLong("video_device_wait_end"));
        LIZLLL(ICameraSwitchTimeExternalService.EventName.stream_find_stream_info_start, jSONObject.optLong("find_stream_info_start"));
        LIZLLL(ICameraSwitchTimeExternalService.EventName.stream_find_stream_info_end, jSONObject.optLong("find_stream_info_end"));
    }

    public final void LIZLLL(ICameraSwitchTimeExternalService.EventName eventName, long j) {
        if (eventName == null || !this.b || j <= 0 || j < this.c || this.d.get(eventName.ordinal()) != null) {
            return;
        }
        this.d.put(eventName.ordinal(), new C920050ZwO(eventName.toString(), j));
    }

    public final long LJFF(ICameraSwitchTimeExternalService.EventName eventName, ICameraSwitchTimeExternalService.EventName eventName2) {
        C920050ZwO c920050ZwO = this.d.get(eventName.ordinal());
        C920050ZwO c920050ZwO2 = this.d.get(eventName2.ordinal());
        if (c920050ZwO != null && c920050ZwO2 != null) {
            long j = c920050ZwO.LIZIZ;
            if (j > 0) {
                long j2 = c920050ZwO2.LIZIZ;
                if (j2 > 0 && j2 - j <= 3600000) {
                    return Math.max(j2 - j, 0L);
                }
                return -1L;
            }
            return -1L;
        }
        return -1L;
    }
}
