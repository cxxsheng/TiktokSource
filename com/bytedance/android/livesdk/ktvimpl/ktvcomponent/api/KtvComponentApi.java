package com.bytedance.android.livesdk.ktvimpl.ktvcomponent.api;

import X.C12M5;
import X.C2467609ex;
import X.C2585809y1;
import com.bytedance.android.live.ktv.common.model.api.WantToSingSongListResponse;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.model.GetListenSongListResponse;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.model.KtvComponentSetting;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.model.KtvSongWaitingListResponse;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.model.OpenKtvComponentResponse;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.model.UpdateAudienceAddSongSettingResponse;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.model.UpdateMultiChorusSettingResponse;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes51.dex */
public interface KtvComponentApi {
    @FormUrlEncoded
    @POST("/webcast/ktv/add_song_prepare_apply/")
    Observable<C12M5<Object>> addSongPrepareApply(@Field("room_id") long j, @Field("silence_status") int i);

    @FormUrlEncoded
    @POST("/webcast/ktv/add_song_prepare_apply_permit/")
    Observable<C12M5<Object>> addSongPrepareApplyPermit(@Field("room_id") long j, @Field("to_user_id") long j2, @Field("to_open_id") String str);

    @FormUrlEncoded
    @POST("/webcast/ktv/want_to_listen/")
    Observable<C12M5<Object>> applyWantListenSong(@Field("room_id") long j, @Field("song_id") long j2);

    @FormUrlEncoded
    @POST("/webcast/ktv/add_song_cancel_prepare_apply/")
    Observable<C12M5<Object>> cancelAddSongPrepareApply(@Field("room_id") long j);

    @FormUrlEncoded
    @POST("/webcast/interact/ktv/choose/song")
    Observable<C12M5<Object>> chooseSong(@Field("room_id") long j, @Field("song_id") long j2, @Field("mode") int i);

    @FormUrlEncoded
    @POST("/webcast/ktv/chorus_pre_add_song/")
    Observable<C12M5<Object>> chorusPreAddSong(@Field("room_id") long j, @Field("song_id") long j2);

    @FormUrlEncoded
    @POST("/webcast/ktv/close_ktv_component/")
    Observable<C12M5<Object>> closeKtvComponent(@Field("room_id") long j, @Field("close_source") int i);

    @GET("/webcast/ktv/get_ktv_component_setting/")
    Observable<C12M5<KtvComponentSetting>> getAudienceSingEnableSetting(@Query("room_id") long j);

    @GET("/webcast/ktv/get_listen_song_list/")
    Observable<C12M5<GetListenSongListResponse>> getListenSongList(@Query("room_id") long j, @Query("want_listen_cursor") String str, @Query("recommend_list_cursor") long j2, @Query("query_id") String str2, @Query("is_first_call") boolean z);

    @GET("/webcast/ktv/get_song_waiting_list/")
    Observable<C12M5<KtvSongWaitingListResponse>> getSongWaitingList(@Query("room_id") long j, @Query("cursor") String str);

    @GET("/webcast/ktv/want_to_sing_song_list/")
    Observable<C12M5<WantToSingSongListResponse>> getWantSingSongList(@Query("room_id") long j, @Query("count") long j2, @Query("cursor") String str);

    @FormUrlEncoded
    @POST("/webcast/ktv/open_ktv_component/")
    Observable<C12M5<OpenKtvComponentResponse>> openKtvComponent(@Field("room_id") long j, @Field("audience_add_song_switch") long j2, @Field("open_source") int i, @Field("auto_turn_on_sing_challenge") boolean z);

    @FormUrlEncoded
    @POST("/webcast/ktv/update_audience_add_song_setting/")
    Observable<C12M5<UpdateAudienceAddSongSettingResponse>> updateAudienceSingEnableSetting(@Field("room_id") long j, @Field("open") boolean z);

    @FormUrlEncoded
    @POST("/webcast/ktv/update_ktv_component_feature_settings/")
    Observable<C12M5<C2467609ex>> updateKtvComponentSetting(@Field("room_id") long j, @Field("stage_hide_lyrics_switch") Boolean bool);

    @FormUrlEncoded
    @POST("/webcast/ktv/update_multi_chorus_setting/")
    Observable<C12M5<UpdateMultiChorusSettingResponse>> updateMultiChorusEnableSetting(@Field("room_id") long j, @Field("open") boolean z);

    @FormUrlEncoded
    @POST("/webcast/ktv/update_real_time_chorus_switch/")
    Observable<C12M5<C2585809y1>> updateRealTimeChorusSwitch(@Field("room_id") long j, @Field("open") boolean z);
}
