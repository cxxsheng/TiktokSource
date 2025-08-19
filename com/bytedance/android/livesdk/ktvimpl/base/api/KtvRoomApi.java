package com.bytedance.android.livesdk.ktvimpl.base.api;

import X.AbstractC19783912Ly;
import X.C0A5V;
import X.C12M5;
import X.C941030aUE;
import com.bytedance.android.live.ktv.common.model.api.FetchAtmosphereVideoInfoResponse;
import com.bytedance.android.live.ktv.common.model.api.GetAtmosphereVideoResponse;
import com.bytedance.android.live.ktv.common.model.api.GetHighScoreSungSongsResponse;
import com.bytedance.android.live.ktv.common.model.api.GetKtvSingingHotResultResponse;
import com.bytedance.android.live.ktv.common.model.api.GetMidiConfigResponse;
import com.bytedance.android.live.ktv.common.model.api.GetOrderedSongListResponse;
import com.bytedance.android.live.ktv.common.model.api.GetUserFollowRelationResponse;
import com.bytedance.android.live.ktv.common.model.api.GroupInfoResponse;
import com.bytedance.android.live.ktv.common.model.api.InGroupInfoResponse;
import com.bytedance.android.live.ktv.common.model.api.KtvChallengeStatusResponse;
import com.bytedance.android.live.ktv.common.model.api.KtvPreviewSongsResponse;
import com.bytedance.android.live.ktv.common.model.api.KtvSingingChallengeOptionParamsResponse;
import com.bytedance.android.live.ktv.common.model.api.KtvUserSongContributorRankResponse;
import com.bytedance.android.live.ktv.common.model.api.KtvUserWeeklyHotRankResponse;
import com.bytedance.android.live.ktv.common.model.api.ReportMidiScoreResponse;
import com.bytedance.android.live.ktv.common.model.api.UpdateSingerStateResponse;
import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSettingResponse;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.Single;

/* loaded from: classes51.dex */
public interface KtvRoomApi {
    @FormUrlEncoded
    @POST("/webcast/ktv/add_song_status_for_rebroadcast/")
    Observable<AbstractC19783912Ly> addSongStatusForRebroadcast(@Field("room_id") long j, @Field("singer_id") long j2, @Field("singer_open_id") String str, @Field("song_id") long j3, @Field(MiPushMessage.KEY_EXTRA) String str2);

    @GET("/webcast/ktv/fetch_atmosphere_video_info/")
    Observable<C12M5<FetchAtmosphereVideoInfoResponse>> fetchAtmosphereVideoInfo(@Query("room_id") Long l, @Query("song_id") Long l2, @Query("song_name") String str, @Query("fetch_type") Integer num);

    @FormUrlEncoded
    @POST("/webcast/ktv/get_atmosphere_video/")
    Observable<C12M5<GetAtmosphereVideoResponse>> getAtmosphereVideoInfoByVid(@Field("room_id") Long l, @Field("vid") String str, @Field("song_id") Long l2, @Field("order_user_id") Long l3, @Field("order_open_id") String str2);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/get_audience_settings/")
    Single<C12M5<ILinkmicAudienceSettingResponse>> getAudienceSettings(@Query("keys") String str, @Query("room_id") long j);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/get_group_info/")
    Observable<C12M5<GroupInfoResponse>> getGroupInfo(@Query("room_id") long j, @Query("group_type") int i);

    @GET("/webcast/ktv/get_high_score_sung_songs/")
    Observable<C12M5<GetHighScoreSungSongsResponse>> getHighScoreSongList(@Query("to_user_id") long j, @Query("to_open_id") String str, @Query("request_type") int i, @Query("room_id") long j2, @Query("offset") long j3, @Query("count") long j4);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/ingroup_delegate/")
    Observable<C12M5<InGroupInfoResponse>> getKtvGroupUser(@Query("group_ids") String str, @Query("type") int i);

    @FormUrlEncoded
    @POST("/webcast/ktv/get_ktv_singing_hot_result/")
    Observable<C12M5<GetKtvSingingHotResultResponse>> getKtvSingingHotResult(@Field("room_id") long j, @Field("singer_id") long j2, @Field("singer_open_id") String str, @Field("singing_start_time") long j3, @Field("song_id") long j4);

    @FormUrlEncoded
    @POST("/webcast/ktv/get_ktv_user_song_contributor_rank/")
    Observable<C12M5<KtvUserSongContributorRankResponse>> getKtvUserContributorHotRank(@Field("song_id") long j, @Field("room_id") long j2, @Field("singer_id") long j3, @Field("singer_open_id") String str);

    @FormUrlEncoded
    @POST("/webcast/ktv/get_ktv_user_weekly_hot_rank_pos/")
    Observable<C12M5<KtvUserWeeklyHotRankResponse>> getKtvUserWeeklyHotRank(@Field("song_id") long j, @Field("room_id") long j2, @Field("singer_id") long j3, @Field("singer_open_id") String str);

    @GET("/webcast/ktv/get_midi_config/")
    Observable<C941030aUE<GetMidiConfigResponse>> getMidiConfig(@Query("room_id") long j);

    @GET("/webcast/linkmic_audience/ktv/get_ordered_song_list/")
    Observable<C12M5<GetOrderedSongListResponse>> getOrderSongList(@Query("room_id") long j, @Query("linker_id") long j2);

    @GET("/webcast/ktv/get_ktv_cold_starting_song_list/")
    Observable<C941030aUE<KtvPreviewSongsResponse>> getPreviewSongs(@Query("room_id") long j, @Query("offset") long j2, @Query("count") long j3);

    @GET("/webcast/ktv/get_singing_challenge_option/")
    Observable<C12M5<KtvSingingChallengeOptionParamsResponse>> getSingingChallengeOptionParams(@Query("room_id") long j);

    @GET("/webcast/ktv/get_singing_challenge_status/")
    Observable<C12M5<KtvChallengeStatusResponse>> getSingingChallengeStatus(@Query("room_id") long j);

    @FormUrlEncoded
    @POST("/webcast/ktv/get_user_follow_relation/")
    Observable<C12M5<GetUserFollowRelationResponse>> getUserFollowRelation(@Field("room_id") long j, @Field("to_user") long j2, @Field("to_user_open_id") String str);

    @FormUrlEncoded
    @PbRequest("linkmic_audience")
    @POST("/webcast/linkmic_audience/group_invite/")
    Observable<AbstractC19783912Ly> inviteGuestToKtvGroup(@Field("room_id") long j, @Field("to_user_id") long j2, @Field("to_open_id") String str, @Field("group_id") long j3);

    @FormUrlEncoded
    @POST("/webcast/ktv/jump_real_time_chorus_room/")
    Observable<C12M5<C0A5V>> jumpRealTimeChorusRoom(@Field("jump_scene") Integer num, @Field("jump_rooms") String str);

    @FormUrlEncoded
    @POST("/webcast/linkmic_audience/ktv/pause_play/")
    Observable<AbstractC19783912Ly> pausePlayMusic(@Field("song_id") long j, @Field("action_type") int i, @Field("room_id") long j2, @Field("song_type") int i2, @Field("to_user_id") long j3, @Field("to_open_id") String str);

    @GET("/webcast/ktv/report_challenge_midi_result/")
    Observable<AbstractC19783912Ly> reportChallengeMidiResult(@Query("room_id") long j, @Query("score") long j2);

    @GET("/webcast/ktv/report_midi_score/")
    Observable<C12M5<ReportMidiScoreResponse>> reportMidiScore(@Query("song_id") long j, @Query("room_id") long j2, @Query("score") double d, @Query("singer_id") long j3, @Query("singer_open_id") String str, @Query("total_lyric_count") long j4, @Query("sung_lyric_count") long j5);

    @FormUrlEncoded
    @POST("/webcast/ktv/singing_challenge_config_changed_notice/")
    Observable<AbstractC19783912Ly> singingChallengeConfigChangedNotice(@Field("room_id") long j, @Field("config_changed_type") int i, @Field("switch_status") long j2, @Field("target_score") long j3, @Field("target_duration_second") long j4, @Field("ktv_challenge_type") int i2);

    @FormUrlEncoded
    @POST("/webcast/ktv/start_singing_challenge_notice/")
    Observable<AbstractC19783912Ly> startSingingChallenge(@Field("room_id") long j);

    @GET("/webcast/ktv/update_real_time_chorus_guest_status/")
    Observable<AbstractC19783912Ly> updateRealtimeChorusGuestStatus(@Query("room_id") long j, @Query("to_users") String str, @Query("status") long j2);

    @FormUrlEncoded
    @POST("/webcast/linkmic_audience/ktv/update_singer_state/")
    Observable<C12M5<UpdateSingerStateResponse>> updateSingerState(@Field("room_id") long j, @Field("linker_id") long j2, @Field("song_id") long j3, @Field("action") int i);
}
