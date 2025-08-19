package com.bytedance.android.live.livepkaudience.linksecurity;

import X.AbstractC19783912Ly;
import X.C12M5;
import com.bytedance.android.live.liveinteract.linksecurity.CheckAudienceLinkersResponse;
import com.bytedance.android.live.network.annotation.PbRequest;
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

    public enum FilterReasonID {
        FilterNone,
        FilterHalfScreenPage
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
    @GET("/webcast/linkmic_audience/check_audience_linkers/")
    Single<C12M5<CheckAudienceLinkersResponse>> checkAudienceLinkers(@Query("room_id") long j, @Query("link_type") int i, @Query("silence_status") int i2, @Query("video_capture_type") int i3, @Query("audio_capture_type") int i4, @Query("filter_reason_id") int i5, @Query("rtc_ext_info") String str);

    @PbRequest("pk")
    @GET("/webcast/linkmic_audience/media_info_change_call_back/")
    Single<AbstractC19783912Ly> guestMediaInfoChangeCallBack(@Query("room_id") long j, @Query("linkmic_id") String str, @Query("rtc_ext_info") String str2, @Query("mix_type") long j2, @Query("video_capture_type") int i, @Query("request_source") String str3);
}
