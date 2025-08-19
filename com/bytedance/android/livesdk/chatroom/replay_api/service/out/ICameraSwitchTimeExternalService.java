package com.bytedance.android.livesdk.chatroom.replay_api.service.out;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public interface ICameraSwitchTimeExternalService {
    void LIZ();

    void LIZIZ(EventName eventName);

    void LIZJ(JSONObject jSONObject);

    void startTrace();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class EventName {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ EventName[] $VALUES;
        public static final EventName first_frame;
        public static final EventName playing;
        public static final EventName start_pull_stream;
        public static final EventName start_switch_stream;
        public static final EventName stream_audio_device_open_end;
        public static final EventName stream_audio_device_open_start;
        public static final EventName stream_find_stream_info_end;
        public static final EventName stream_find_stream_info_start;
        public static final EventName stream_first_audio_frame_decode_end;
        public static final EventName stream_first_audio_package_end;
        public static final EventName stream_first_frame_from_player_core;
        public static final EventName stream_first_frame_render_end;
        public static final EventName stream_first_video_frame_decode_end;
        public static final EventName stream_first_video_package_end;
        public static final EventName stream_player_dns_analysis_end;
        public static final EventName stream_prepare_block_end;
        public static final EventName stream_prepare_end;
        public static final EventName stream_sdk_dns_analysis_end;
        public static final EventName stream_set_surface_time;
        public static final EventName stream_start;
        public static final EventName stream_tcp_connect_end;
        public static final EventName stream_tcp_first_package_end;
        public static final EventName stream_tfo_fall_back_time;
        public static final EventName stream_video_device_open_end;
        public static final EventName stream_video_device_open_start;
        public static final EventName stream_video_device_wait_end;
        public static final EventName stream_video_device_wait_start;

        public static EnumEntries<EventName> getEntries() {
            return $ENTRIES;
        }

        public static EventName[] values() {
            return (EventName[]) $VALUES.clone();
        }

        static {
            EventName eventName = new EventName("start_switch_stream", 0);
            start_switch_stream = eventName;
            EventName eventName2 = new EventName("start_pull_stream", 1);
            start_pull_stream = eventName2;
            EventName eventName3 = new EventName("first_frame", 2);
            first_frame = eventName3;
            EventName eventName4 = new EventName("playing", 3);
            playing = eventName4;
            EventName eventName5 = new EventName("stream_start", 4);
            stream_start = eventName5;
            EventName eventName6 = new EventName("stream_sdk_dns_analysis_end", 5);
            stream_sdk_dns_analysis_end = eventName6;
            EventName eventName7 = new EventName("stream_prepare_block_end", 6);
            stream_prepare_block_end = eventName7;
            EventName eventName8 = new EventName("stream_player_dns_analysis_end", 7);
            stream_player_dns_analysis_end = eventName8;
            EventName eventName9 = new EventName("stream_tfo_fall_back_time", 8);
            stream_tfo_fall_back_time = eventName9;
            EventName eventName10 = new EventName("stream_tcp_connect_end", 9);
            stream_tcp_connect_end = eventName10;
            EventName eventName11 = new EventName("stream_tcp_first_package_end", 10);
            stream_tcp_first_package_end = eventName11;
            EventName eventName12 = new EventName("stream_first_video_package_end", 11);
            stream_first_video_package_end = eventName12;
            EventName eventName13 = new EventName("stream_first_audio_package_end", 12);
            stream_first_audio_package_end = eventName13;
            EventName eventName14 = new EventName("stream_first_video_frame_decode_end", 13);
            stream_first_video_frame_decode_end = eventName14;
            EventName eventName15 = new EventName("stream_first_audio_frame_decode_end", 14);
            stream_first_audio_frame_decode_end = eventName15;
            EventName eventName16 = new EventName("stream_first_frame_from_player_core", 15);
            stream_first_frame_from_player_core = eventName16;
            EventName eventName17 = new EventName("stream_first_frame_render_end", 16);
            stream_first_frame_render_end = eventName17;
            EventName eventName18 = new EventName("stream_video_device_open_start", 17);
            stream_video_device_open_start = eventName18;
            EventName eventName19 = new EventName("stream_video_device_open_end", 18);
            stream_video_device_open_end = eventName19;
            EventName eventName20 = new EventName("stream_audio_device_open_start", 19);
            stream_audio_device_open_start = eventName20;
            EventName eventName21 = new EventName("stream_audio_device_open_end", 20);
            stream_audio_device_open_end = eventName21;
            EventName eventName22 = new EventName("stream_prepare_end", 21);
            stream_prepare_end = eventName22;
            EventName eventName23 = new EventName("stream_set_surface_time", 22);
            stream_set_surface_time = eventName23;
            EventName eventName24 = new EventName("stream_video_device_wait_start", 23);
            stream_video_device_wait_start = eventName24;
            EventName eventName25 = new EventName("stream_video_device_wait_end", 24);
            stream_video_device_wait_end = eventName25;
            EventName eventName26 = new EventName("stream_find_stream_info_start", 25);
            stream_find_stream_info_start = eventName26;
            EventName eventName27 = new EventName("stream_find_stream_info_end", 26);
            stream_find_stream_info_end = eventName27;
            EventName[] eventNameArr = {eventName, eventName2, eventName3, eventName4, eventName5, eventName6, eventName7, eventName8, eventName9, eventName10, eventName11, eventName12, eventName13, eventName14, eventName15, eventName16, eventName17, eventName18, eventName19, eventName20, eventName21, eventName22, eventName23, eventName24, eventName25, eventName26, eventName27};
            $VALUES = eventNameArr;
            $ENTRIES = EnumEntriesKt.enumEntries(eventNameArr);
        }

        public static EventName valueOf(String str) {
            return (EventName) Enum.valueOf(EventName.class, str);
        }

        public EventName(String str, int i) {
        }
    }
}
