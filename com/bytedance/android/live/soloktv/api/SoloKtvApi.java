package com.bytedance.android.live.soloktv.api;

import X.C0A5V;
import X.C12M5;
import com.bytedance.android.live.ktv.common.model.api.PromptsResult;
import com.bytedance.android.live.soloktv.model.PersonalKaraokeAnchorGetSongInfoResponse;
import com.bytedance.android.live.soloktv.model.PersonalKaraokeKtvLiveRoomRecommendResponse;
import com.bytedance.android.live.soloktv.model.PersonalKaraokeTabListResponse;
import com.bytedance.android.live.soloktv.model.TemplateListResponseData;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes51.dex */
public interface SoloKtvApi {
    @FormUrlEncoded
    @POST("/webcast/ktv_profit/personal_karaoke_order_song/")
    Observable<C12M5<PromptsResult>> addSong(@Field("song_id") long j, @Field("song_type") int i, @Field("add_song_source") int i2);

    @GET("/webcast/ktv_profit/personal_karaoke_anchor_get_song_info/")
    Observable<C12M5<PersonalKaraokeAnchorGetSongInfoResponse>> anchorGetSongInfo(@Query("song_id") long j);

    @GET("/webcast/ktv_profit/edit/get_karaoke_lyric_template_list/")
    Observable<C12M5<TemplateListResponseData>> getKaraokeLyricTemplateList();

    @GET("/webcast/ktv_profit/personal_karaoke_ktv_live_room_recommend/")
    Observable<C12M5<PersonalKaraokeKtvLiveRoomRecommendResponse>> getRecommendKtvLiveRoom();

    @FormUrlEncoded
    @POST("/webcast/ktv/jump_real_time_chorus_room/")
    Observable<C12M5<C0A5V>> jumpRealTimeChorusRoom(@Field("jump_scene") Integer num, @Field("jump_rooms") String str);

    @GET("/webcast/ktv_profit/personal_karaoke_tab_list/")
    Observable<C12M5<PersonalKaraokeTabListResponse>> syncPersonalKaraokeTabList();
}
