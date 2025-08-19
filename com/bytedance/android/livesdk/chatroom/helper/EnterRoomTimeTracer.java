package com.bytedance.android.livesdk.chatroom.helper;

import X.C920060ZwP;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class EnterRoomTimeTracer extends BaseMonitor {
    public static Boolean LJJIJL = Boolean.TRUE;
    public String LIZ;
    public long LIZIZ;
    public boolean LIZJ;
    public Map<String, String> LIZLLL;
    public JSONObject LJ;
    public final SparseArray<C920060ZwP> LJFF = new SparseArray<>();
    public boolean LJI = false;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;
    public Map<String, String> LJIILL;
    public boolean LJIILLIIL;
    public boolean LJIIZILJ;
    public long LJIJ;
    public long LJIJI;
    public String LJIJJ;
    public String LJIJJLI;
    public String LJIL;
    public String LJJ;
    public String LJJI;
    public int LJJIFFI;
    public String LJJII;
    public int LJJIII;
    public Boolean LJJIIJ;
    public Integer LJJIIJZLJL;
    public Boolean LJJIIZ;
    public Integer LJJIIZI;
    public Integer LJJIJ;
    public Integer LJJIJIIJI;
    public Integer LJJIJIIJIL;
    public Long LJJIJIL;

    public enum EventName {
        touch_up_click,
        start_enter_room,
        start_request_feed,
        end_request_feed,
        start_request_room,
        end_request_room,
        start_setup,
        end_setup,
        room_container_build,
        play_container_build,
        play_container_end,
        start_pull_stream,
        first_frame,
        playing,
        stream_start,
        stream_sdk_dns_analysis_end,
        end_p0_widget_load,
        stream_prepare_block_end,
        stream_player_dns_analysis_end,
        stream_tfo_fall_back_time,
        stream_tcp_connect_end,
        stream_tcp_first_package_end,
        stream_first_video_package_end,
        stream_first_audio_package_end,
        stream_first_video_frame_decode_end,
        stream_first_audio_frame_decode_end,
        stream_first_frame_from_player_core,
        stream_first_frame_render_end,
        stream_video_device_open_start,
        stream_video_device_open_end,
        stream_audio_device_open_start,
        stream_audio_device_open_end,
        stream_prepare_end,
        stream_set_surface_time,
        stream_video_device_wait_start,
        stream_video_device_wait_end,
        stream_find_stream_info_start,
        stream_find_stream_info_end,
        vs_video_player_try_play,
        render_view_bind,
        render_view_surface_ready,
        surface_control_first_frame
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:175:0x06e2  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x088b  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x09f1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJI(com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient r21, java.util.Map r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2572
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.helper.EnterRoomTimeTracer.LJIJI(com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient, java.util.Map):void");
    }

    public final void LJIL() {
        this.LIZJ = false;
        this.LJFF.clear();
        this.LIZIZ = 0L;
        this.LIZLLL = null;
        this.LJ = null;
        this.LIZ = null;
        this.LJII = false;
        this.LJIIIZ = false;
        this.LJIIIIZZ = false;
        this.LJIIJ = null;
        this.LJIJJLI = null;
        this.LJIIL = false;
        this.LJIILIIL = false;
        this.LJIILLIIL = false;
        this.LJIJ = 0L;
        this.LJIJI = 0L;
        this.LJJIIJZLJL = null;
        this.LJJIIZ = null;
        this.LJJIIZI = null;
        this.LJJIJ = null;
        this.LJJIJIIJI = null;
        this.LJJIJIIJIL = null;
        this.LJJIJIL = null;
    }

    public final void LJIIZILJ(EventName eventName) {
        LJIJ(eventName, System.currentTimeMillis());
    }

    public final long LJIJJLI(EventName eventName) {
        C920060ZwP c920060ZwP = this.LJFF.get(eventName.ordinal());
        if (c920060ZwP != null) {
            return c920060ZwP.LIZIZ;
        }
        return -1L;
    }

    public final void LJJ(Bundle bundle) {
        if (bundle != null && !this.LIZJ) {
            Bundle enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(bundle);
            if (enterLiveExtra != null && enterLiveExtra.getBoolean("live.intent.extra.IS_BACK_PRE_ROOM_NOW", false)) {
                return;
            }
            long j = bundle.getLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME", -1L);
            String string = bundle.getString("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_TYPE", "");
            if (j >= 0 && !TextUtils.isEmpty(string)) {
                this.LIZJ = true;
                if (this.LJFF.get(EventName.playing.ordinal()) == null) {
                    this.LJFF.clear();
                }
                this.LIZIZ = j;
                this.LIZ = string;
                long j2 = bundle.getLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_TOUCH_UP_START_TIME");
                if (j2 > 0) {
                    LJIJ(EventName.touch_up_click, j2);
                }
                LJIJ(EventName.start_enter_room, j);
                LJIJ(EventName.start_request_feed, bundle.getLong("live.intent.extra.EXTRA_FEED_REQUEST_START_TIME"));
                LJIJ(EventName.end_request_feed, bundle.getLong("live.intent.extra.EXTRA_FEED_REQUEST_END_TIME"));
                LJIJ(EventName.start_request_room, bundle.getLong("live.intent.extra.EXTRA_ROOM_REQUEST_START_TIME"));
                LJIJ(EventName.end_request_room, bundle.getLong("live.intent.extra.EXTRA_ROOM_REQUEST_END_TIME"));
                LJIJ(EventName.start_setup, bundle.getLong("live.intent.extra.EXTRA_BEGIN_START_ACTIVITY_TIME"));
                LJIJ(EventName.start_pull_stream, bundle.getLong("live.intent.extra.EXTRA_START_PULL_STREAM"));
                LJIJ(EventName.end_setup, bundle.getLong("live.intent.extra.EXTRA_ACTIVITY_ON_CREATE_TIME"));
                LJIJ(EventName.room_container_build, bundle.getLong("live.intent.extra.EXTRA_LIVE_ROOM_FRAGMENT_CREATE"));
                LJIJ(EventName.play_container_build, bundle.getLong("live.intent.extra.EXTRA_LIVE_PLAY_FRAGMENT_CREATE"));
                LJIJ(EventName.play_container_end, bundle.getLong("live.intent.extra.EXTRA_LIVE_PLAY_FRAGMENT_END"));
                this.LJII = bundle.getBoolean("live.intent.extra.EXTRA_LIVE_PRE_PULL_STREAM", this.LJII);
                this.LJIIIZ = bundle.getBoolean("live.intent.extra.EXTRA_LIVE_SCHEMA_ENTER_REQUEST_PULL", this.LJIIIZ);
                this.LJIIIIZZ = bundle.getBoolean("live.intent.extra.EXTRA_LIVE_HAS_STREAM_ADDR", this.LJIIIIZZ);
                this.LJIIJ = String.valueOf(LiveMode.valueOf(bundle.getInt("live.intent.extra.STREAM_TYPE", 0)).ordinal());
                this.LJIILJJIL = bundle.getBoolean("live.intent.extra.EXTRA_LIVE_IS_HIT_CACHE", false);
                this.LJIIZILJ = bundle.getBoolean("is_surfaceview", false);
                if (bundle.containsKey("enter_room_num")) {
                    this.LJJIIJZLJL = Integer.valueOf(bundle.getInt("enter_room_num", 0));
                    bundle.remove("enter_room_num");
                }
                if (bundle.containsKey("auto_enter")) {
                    this.LJJIIZ = Boolean.valueOf(bundle.getBoolean("auto_enter", false));
                    bundle.remove("auto_enter");
                }
                if (bundle.containsKey("is_from_preview")) {
                    this.LJJIIZI = Integer.valueOf(bundle.getInt("is_from_preview", 0));
                    bundle.remove("is_from_preview");
                }
                if (bundle.containsKey("is_enter_from_other_channel")) {
                    this.LJJIJ = Integer.valueOf(bundle.getInt("is_enter_from_other_channel", 0));
                    bundle.remove("is_enter_from_other_channel");
                }
                if (bundle.containsKey("is_plugin_install_when_enter_room")) {
                    this.LJJIJIIJI = Integer.valueOf(bundle.getInt("is_plugin_install_when_enter_room", 0));
                    bundle.remove("is_plugin_install_when_enter_room");
                }
                if (bundle.containsKey("is_plugin_load_when_enter_room")) {
                    this.LJJIJIIJIL = Integer.valueOf(bundle.getInt("is_plugin_load_when_enter_room", 0));
                    bundle.remove("is_plugin_load_when_enter_room");
                }
                if (bundle.containsKey("try_enter_room_time")) {
                    this.LJJIJIL = Long.valueOf(bundle.getLong("try_enter_room_time", 0L));
                    bundle.remove("try_enter_room_time");
                }
            }
        }
    }

    public final void LJIJ(EventName eventName, long j) {
        if (j > 0) {
            if ((eventName != EventName.touch_up_click && j < this.LIZIZ) || this.LJFF.get(eventName.ordinal()) != null) {
                return;
            }
            this.LJFF.put(eventName.ordinal(), new C920060ZwP(eventName.toString(), j));
        }
    }

    public final long LJIJJ(EventName eventName, EventName eventName2) {
        C920060ZwP c920060ZwP = this.LJFF.get(eventName.ordinal());
        C920060ZwP c920060ZwP2 = this.LJFF.get(eventName2.ordinal());
        if (c920060ZwP != null && c920060ZwP2 != null) {
            long j = c920060ZwP.LIZIZ;
            if (j > 0) {
                long j2 = c920060ZwP2.LIZIZ;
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
