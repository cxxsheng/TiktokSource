package com.bytedance.android.live.liveinteract.component.api.multilink.dynamiclink;

import X.C0PA5;
import X.C0PC6;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class MultiLinkHybMediaChangeAction implements C0PC6 {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MultiLinkHybMediaChangeAction[] $VALUES;
    public static final C0PA5 Companion;
    public static final MultiLinkHybMediaChangeAction LiveCoreResumePlay;
    public static final MultiLinkHybMediaChangeAction LiveCoreStopPlay;
    public static final MultiLinkHybMediaChangeAction LiveCoreSwitchResolution;
    public static final MultiLinkHybMediaChangeAction MuteLocalAudio;
    public static final MultiLinkHybMediaChangeAction MuteLocalVideo;
    public static final MultiLinkHybMediaChangeAction MuteOtherAudio;
    public static final MultiLinkHybMediaChangeAction MuteOtherRoomAudio;
    public static final MultiLinkHybMediaChangeAction MuteOtherVideo;
    public static final MultiLinkHybMediaChangeAction RTC_SET_AUDIO_ENCODE_CONFIG;
    public static final MultiLinkHybMediaChangeAction RTC_SET_AUDIO_SCENARIO;
    public static final MultiLinkHybMediaChangeAction RtcJoinRtcExRoom;
    public static final MultiLinkHybMediaChangeAction RtcLeaveRtcExRoom;
    public static final MultiLinkHybMediaChangeAction RtcPauseForwardStreamToOtherRooms;
    public static final MultiLinkHybMediaChangeAction RtcResumeForwardStreamToOtherRooms;
    public static final MultiLinkHybMediaChangeAction RtcSendBinaryMessageToUser;
    public static final MultiLinkHybMediaChangeAction RtcSendRoomBinaryMessage;
    public static final MultiLinkHybMediaChangeAction RtcSendRoomTextMessage;
    public static final MultiLinkHybMediaChangeAction RtcSendTextMessageToUser;
    public static final MultiLinkHybMediaChangeAction RtcSetLocalUserVisibility;
    public static final MultiLinkHybMediaChangeAction RtcSetSingleViewMode;
    public static final MultiLinkHybMediaChangeAction RtcStartForwardStreamToOtherRooms;
    public static final MultiLinkHybMediaChangeAction RtcStopForwardStreamToOtherRooms;
    public static final MultiLinkHybMediaChangeAction RtcSubscribeAllRemoteAudioStreams;
    public static final MultiLinkHybMediaChangeAction RtcSubscribeAllRemoteVideoStreams;
    public static final MultiLinkHybMediaChangeAction RtcSubscribeExRoomStream;
    public static final MultiLinkHybMediaChangeAction RtcSubscribeRemoteAudioStream;
    public static final MultiLinkHybMediaChangeAction RtcSubscribeRemoteVideoStream;
    public static final MultiLinkHybMediaChangeAction RtcSwitchStreamMixType;
    public static final MultiLinkHybMediaChangeAction RtcUnSubscribeExRoomStream;
    public static final MultiLinkHybMediaChangeAction RtcUpdateForwardStreamToOtherRoomsConfig;
    public static final MultiLinkHybMediaChangeAction RtcUpdateRtcExtInfo;
    public static final MultiLinkHybMediaChangeAction RtcUpdateToken;
    public final String actionType;

    public static EnumEntries<MultiLinkHybMediaChangeAction> getEntries() {
        return $ENTRIES;
    }

    public final String getActionType() {
        return this.actionType;
    }

    public static MultiLinkHybMediaChangeAction[] values() {
        return (MultiLinkHybMediaChangeAction[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v68, types: [X.0PA5] */
    static {
        MultiLinkHybMediaChangeAction multiLinkHybMediaChangeAction = new MultiLinkHybMediaChangeAction("RtcSetLocalUserVisibility", 0, "rtc_set_local_user_visibility");
        RtcSetLocalUserVisibility = multiLinkHybMediaChangeAction;
        MultiLinkHybMediaChangeAction multiLinkHybMediaChangeAction2 = new MultiLinkHybMediaChangeAction("RtcUpdateToken", 1, "rtc_update_token");
        RtcUpdateToken = multiLinkHybMediaChangeAction2;
        MultiLinkHybMediaChangeAction multiLinkHybMediaChangeAction3 = new MultiLinkHybMediaChangeAction("RtcSendTextMessageToUser", 2, "rtc_send_txt_msg_to_user");
        RtcSendTextMessageToUser = multiLinkHybMediaChangeAction3;
        MultiLinkHybMediaChangeAction multiLinkHybMediaChangeAction4 = new MultiLinkHybMediaChangeAction("RtcSendRoomTextMessage", 3, "rtc_send_room_txt_msg");
        RtcSendRoomTextMessage = multiLinkHybMediaChangeAction4;
        MultiLinkHybMediaChangeAction multiLinkHybMediaChangeAction5 = new MultiLinkHybMediaChangeAction("RtcSendBinaryMessageToUser", 4, "rtc_send_binary_msg_to_user");
        RtcSendBinaryMessageToUser = multiLinkHybMediaChangeAction5;
        MultiLinkHybMediaChangeAction multiLinkHybMediaChangeAction6 = new MultiLinkHybMediaChangeAction("RtcSendRoomBinaryMessage", 5, "rtc_send_room_binary_msg");
        RtcSendRoomBinaryMessage = multiLinkHybMediaChangeAction6;
        MultiLinkHybMediaChangeAction multiLinkHybMediaChangeAction7 = new MultiLinkHybMediaChangeAction("RtcStartForwardStreamToOtherRooms", 6, "rtc_start_forward_stream_to_other_rooms");
        RtcStartForwardStreamToOtherRooms = multiLinkHybMediaChangeAction7;
        MultiLinkHybMediaChangeAction multiLinkHybMediaChangeAction8 = new MultiLinkHybMediaChangeAction("RtcUpdateForwardStreamToOtherRoomsConfig", 7, "rtc_update_forward_stream_to_other_rooms_config");
        RtcUpdateForwardStreamToOtherRoomsConfig = multiLinkHybMediaChangeAction8;
        MultiLinkHybMediaChangeAction multiLinkHybMediaChangeAction9 = new MultiLinkHybMediaChangeAction("RtcStopForwardStreamToOtherRooms", 8, "rtc_stop_forward_stream_to_other_rooms");
        RtcStopForwardStreamToOtherRooms = multiLinkHybMediaChangeAction9;
        MultiLinkHybMediaChangeAction multiLinkHybMediaChangeAction10 = new MultiLinkHybMediaChangeAction("RtcPauseForwardStreamToOtherRooms", 9, "rtc_pause_forward_stream_to_other_rooms");
        RtcPauseForwardStreamToOtherRooms = multiLinkHybMediaChangeAction10;
        MultiLinkHybMediaChangeAction multiLinkHybMediaChangeAction11 = new MultiLinkHybMediaChangeAction("RtcResumeForwardStreamToOtherRooms", 10, "rtc_resume_forward_stream_to_other_rooms");
        RtcResumeForwardStreamToOtherRooms = multiLinkHybMediaChangeAction11;
        MultiLinkHybMediaChangeAction multiLinkHybMediaChangeAction12 = new MultiLinkHybMediaChangeAction("MuteLocalVideo", 11, "mute_local_video");
        MuteLocalVideo = multiLinkHybMediaChangeAction12;
        MultiLinkHybMediaChangeAction multiLinkHybMediaChangeAction13 = new MultiLinkHybMediaChangeAction("MuteLocalAudio", 12, "mute_local_audio");
        MuteLocalAudio = multiLinkHybMediaChangeAction13;
        MultiLinkHybMediaChangeAction multiLinkHybMediaChangeAction14 = new MultiLinkHybMediaChangeAction("MuteOtherVideo", 13, "mute_other_video");
        MuteOtherVideo = multiLinkHybMediaChangeAction14;
        MultiLinkHybMediaChangeAction multiLinkHybMediaChangeAction15 = new MultiLinkHybMediaChangeAction("MuteOtherAudio", 14, "mute_other_audio");
        MuteOtherAudio = multiLinkHybMediaChangeAction15;
        MultiLinkHybMediaChangeAction multiLinkHybMediaChangeAction16 = new MultiLinkHybMediaChangeAction("MuteOtherRoomAudio", 15, "mute_other_room_audio");
        MuteOtherRoomAudio = multiLinkHybMediaChangeAction16;
        MultiLinkHybMediaChangeAction multiLinkHybMediaChangeAction17 = new MultiLinkHybMediaChangeAction("RtcSubscribeRemoteVideoStream", 16, "rtc_subscribe_remote_video_stream");
        RtcSubscribeRemoteVideoStream = multiLinkHybMediaChangeAction17;
        MultiLinkHybMediaChangeAction multiLinkHybMediaChangeAction18 = new MultiLinkHybMediaChangeAction("RtcSubscribeRemoteAudioStream", 17, "rtc_subscribe_remote_audio_stream");
        RtcSubscribeRemoteAudioStream = multiLinkHybMediaChangeAction18;
        MultiLinkHybMediaChangeAction multiLinkHybMediaChangeAction19 = new MultiLinkHybMediaChangeAction("RtcSubscribeAllRemoteVideoStreams", 18, "rtc_subscribe_all_remote_video_streams");
        RtcSubscribeAllRemoteVideoStreams = multiLinkHybMediaChangeAction19;
        MultiLinkHybMediaChangeAction multiLinkHybMediaChangeAction20 = new MultiLinkHybMediaChangeAction("RtcSubscribeAllRemoteAudioStreams", 19, "rtc_subscribe_all_remote_audio_streams");
        RtcSubscribeAllRemoteAudioStreams = multiLinkHybMediaChangeAction20;
        MultiLinkHybMediaChangeAction multiLinkHybMediaChangeAction21 = new MultiLinkHybMediaChangeAction("RtcUpdateRtcExtInfo", 20, "update_rtc_ext_info");
        RtcUpdateRtcExtInfo = multiLinkHybMediaChangeAction21;
        MultiLinkHybMediaChangeAction multiLinkHybMediaChangeAction22 = new MultiLinkHybMediaChangeAction("RtcJoinRtcExRoom", 21, "join_rtc_ex_room");
        RtcJoinRtcExRoom = multiLinkHybMediaChangeAction22;
        MultiLinkHybMediaChangeAction multiLinkHybMediaChangeAction23 = new MultiLinkHybMediaChangeAction("RtcLeaveRtcExRoom", 22, "leave_rtc_ex_room");
        RtcLeaveRtcExRoom = multiLinkHybMediaChangeAction23;
        MultiLinkHybMediaChangeAction multiLinkHybMediaChangeAction24 = new MultiLinkHybMediaChangeAction("RTC_SET_AUDIO_SCENARIO", 23, "rtc_set_audio_scenario");
        RTC_SET_AUDIO_SCENARIO = multiLinkHybMediaChangeAction24;
        MultiLinkHybMediaChangeAction multiLinkHybMediaChangeAction25 = new MultiLinkHybMediaChangeAction("RTC_SET_AUDIO_ENCODE_CONFIG", 24, "rtc_set_audio_encode_config");
        RTC_SET_AUDIO_ENCODE_CONFIG = multiLinkHybMediaChangeAction25;
        MultiLinkHybMediaChangeAction multiLinkHybMediaChangeAction26 = new MultiLinkHybMediaChangeAction("RtcSubscribeExRoomStream", 25, "rtc_subscribe_ex_room_stream");
        RtcSubscribeExRoomStream = multiLinkHybMediaChangeAction26;
        MultiLinkHybMediaChangeAction multiLinkHybMediaChangeAction27 = new MultiLinkHybMediaChangeAction("RtcUnSubscribeExRoomStream", 26, "rtc_unsubscribe_ex_room_stream");
        RtcUnSubscribeExRoomStream = multiLinkHybMediaChangeAction27;
        MultiLinkHybMediaChangeAction multiLinkHybMediaChangeAction28 = new MultiLinkHybMediaChangeAction("RtcSetSingleViewMode", 27, "rtc_set_single_view_mode");
        RtcSetSingleViewMode = multiLinkHybMediaChangeAction28;
        MultiLinkHybMediaChangeAction multiLinkHybMediaChangeAction29 = new MultiLinkHybMediaChangeAction("RtcSwitchStreamMixType", 28, "rtc_set_stream_mix_type");
        RtcSwitchStreamMixType = multiLinkHybMediaChangeAction29;
        MultiLinkHybMediaChangeAction multiLinkHybMediaChangeAction30 = new MultiLinkHybMediaChangeAction("LiveCoreStopPlay", 29, "live_core_stop_play");
        LiveCoreStopPlay = multiLinkHybMediaChangeAction30;
        MultiLinkHybMediaChangeAction multiLinkHybMediaChangeAction31 = new MultiLinkHybMediaChangeAction("LiveCoreResumePlay", 30, "live_core_resume_play");
        LiveCoreResumePlay = multiLinkHybMediaChangeAction31;
        MultiLinkHybMediaChangeAction multiLinkHybMediaChangeAction32 = new MultiLinkHybMediaChangeAction("LiveCoreSwitchResolution", 31, "live_core_switch_resolution");
        LiveCoreSwitchResolution = multiLinkHybMediaChangeAction32;
        MultiLinkHybMediaChangeAction[] multiLinkHybMediaChangeActionArr = {multiLinkHybMediaChangeAction, multiLinkHybMediaChangeAction2, multiLinkHybMediaChangeAction3, multiLinkHybMediaChangeAction4, multiLinkHybMediaChangeAction5, multiLinkHybMediaChangeAction6, multiLinkHybMediaChangeAction7, multiLinkHybMediaChangeAction8, multiLinkHybMediaChangeAction9, multiLinkHybMediaChangeAction10, multiLinkHybMediaChangeAction11, multiLinkHybMediaChangeAction12, multiLinkHybMediaChangeAction13, multiLinkHybMediaChangeAction14, multiLinkHybMediaChangeAction15, multiLinkHybMediaChangeAction16, multiLinkHybMediaChangeAction17, multiLinkHybMediaChangeAction18, multiLinkHybMediaChangeAction19, multiLinkHybMediaChangeAction20, multiLinkHybMediaChangeAction21, multiLinkHybMediaChangeAction22, multiLinkHybMediaChangeAction23, multiLinkHybMediaChangeAction24, multiLinkHybMediaChangeAction25, multiLinkHybMediaChangeAction26, multiLinkHybMediaChangeAction27, multiLinkHybMediaChangeAction28, multiLinkHybMediaChangeAction29, multiLinkHybMediaChangeAction30, multiLinkHybMediaChangeAction31, multiLinkHybMediaChangeAction32};
        $VALUES = multiLinkHybMediaChangeActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(multiLinkHybMediaChangeActionArr);
        Companion = new Object() { // from class: X.0PA5
        };
    }

    public static MultiLinkHybMediaChangeAction valueOf(String str) {
        return (MultiLinkHybMediaChangeAction) Enum.valueOf(MultiLinkHybMediaChangeAction.class, str);
    }

    public MultiLinkHybMediaChangeAction(String str, int i, String str2) {
        this.actionType = str2;
    }
}
