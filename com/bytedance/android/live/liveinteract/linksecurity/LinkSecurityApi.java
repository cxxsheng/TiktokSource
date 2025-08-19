package com.bytedance.android.live.liveinteract.linksecurity;

import X.AbstractC19783912Ly;
import X.C12M5;
import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.android.livesdk.link.model.ICheckLinkersResult;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Single;

/* loaded from: classes52.dex */
public interface LinkSecurityApi {

    public enum AudioCaptureType {
        AUDIO_CAPTURE_DEVICE_UNKNOWN,
        AUDIO_CAPTURE_DEVICE_NONE,
        AUDIO_CAPTURE_DEVICE_ING
    }

    public enum AudioPublishType {
        AUDIO_PUBLISH_DEVICE_UNKNOWN,
        AUDIO_PUBLISH_STATUS_NONE,
        AUDIO_PUBLISH_STATUS_ING
    }

    public enum CheckAudienceLinkersAction {
        CheckAudienceLinkersAction_None,
        CheckAudienceLinkersAction_Silence,
        CheckAudienceLinkersAction_UnSilence,
        CheckAudienceLinkersAction_Leave
    }

    public enum FilterReasonID {
        FilterNone,
        FilterHalfScreenPage
    }

    public enum MixStreamType {
        UNKNOWN,
        SERVER,
        CLIENT_LIVE_CORE,
        CLIENT_RTC
    }

    public enum VideoCaptureType {
        VIDEO_CAPTURE_DEVICE_UNKNOWN,
        VIDEO_CAPTURE_DEVICE_NONE,
        VIDEO_CAPTURE_VIDEO,
        VIDEO_CAPTURE_RADIO_MODE,
        VIDEO_CAPTURE_RTC_BLACK_FRAME_MODE
    }

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/ack_message/")
    Single<AbstractC19783912Ly> ackMessage(@Query("room_id") long j, @Query("ack_message") String str);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/check_linkers/")
    Single<C12M5<ICheckLinkersResult>> checkAnchorLinkers(@Query("room_id") long j, @Query("linkmic_id_list") String str, @Query("request_source") String str2, @Query("mix_type") int i, @Query("rtc_ext_info") String str3, @Query("video_capture_type") int i2);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/check_audience_linkers/")
    Single<C12M5<CheckAudienceLinkersResponse>> checkAudienceLinkers(@Query("room_id") long j, @Query("link_type") int i, @Query("silence_status") int i2, @Query("video_capture_type") int i3, @Query("audio_capture_type") int i4, @Query("filter_reason_id") int i5, @Query("rtc_ext_info") String str, @Query("request_source") String str2);
}
