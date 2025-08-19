package com.bytedance.android.livesdk.ktvimpl.realtimechorus.api;

import X.C12M5;
import com.bytedance.android.live.ktv.common.model.api.GetRealTimeChorusSettingResponse;
import com.bytedance.android.live.ktv.common.model.api.JoinRealTimeChorusResponse;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes8.dex */
public interface RealTimeChorusApi {
    @GET("/webcast/ktv/get_real_time_chorus_setting/")
    Observable<C12M5<GetRealTimeChorusSettingResponse>> getChorusSetting(@Query("room_id") long j);

    @POST("/webcast/ktv/join_chorus/")
    Observable<C12M5<JoinRealTimeChorusResponse>> joinChorus(@Query("room_id") long j, @Query("chorus_id") long j2, @Query("song_id") long j3);

    @POST("/webcast/ktv/leave_chorus/")
    Observable<C12M5<Object>> leaveChorus(@Query("room_id") long j, @Query("chorus_id") long j2, @Query("average_midi_score") double d, @Query("leave_type") int i, @Query("user_type") int i2, @Query("midi_tatal_score") double d2);

    @POST("/webcast/ktv/leave_chorus/")
    Observable<C12M5<Object>> leaveChorus(@Query("room_id") long j, @Query("chorus_id") String str, @Query("leave_type") int i, @Query("user_type") int i2);

    @POST("/webcast/ktv/report_client_chorus_info/")
    Observable<C12M5<Object>> reportClientChorusInfo(@Query("room_id") long j, @Query("chorus_id") long j2, @Query("segment") long j3, @Query("single_segment_midi_score") double d, @Query("average_midi_score") double d2, @Query("volume") long j4, @Query("network_status") long j5, @Query("report_type") int i);

    @POST("/webcast/ktv/report_tuning_info/")
    Observable<C12M5<Object>> reportTunningInfo(@Query("room_id") long j, @Query("singer_volume") long j2, @Query("accompaniment_volume") long j3, @Query("chorus_singers_volume") long j4, @Query("lyric_switch") long j5, @Query("original_song_switch") long j6, @Query("tuning_effect") String str);
}
