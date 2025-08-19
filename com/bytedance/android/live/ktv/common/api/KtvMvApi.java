package com.bytedance.android.live.ktv.common.api;

import X.AbstractC19783912Ly;
import X.C12M5;
import com.bytedance.android.livesdk.ktvapi.model.mv.GetMVListResponse;
import com.bytedance.android.livesdk.ktvapi.model.mv.GetOfficialMVListResponse;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes51.dex */
public interface KtvMvApi {
    @GET("/webcast/ktv_profit/change_mv/")
    Observable<C12M5<GetOfficialMVListResponse>> changeMv(@Query("room_id") long j, @Query("mv_id_list") List<String> list);

    @GET("/webcast/ktv_profit/choose_mv/")
    Observable<AbstractC19783912Ly> chooseMv(@Query("room_id") long j, @Query("song_id") long j2, @Query("singer_id") long j3, @Query("singer_open_id") String str, @Query("mv_id") String str2, @Query("ktv_mv_type") int i, @Query("need_play") boolean z);

    @GET("/webcast/ktv_profit/get_mv_list/")
    Observable<C12M5<GetMVListResponse>> getMVList(@Query("room_id") long j, @Query("min_cursor") long j2, @Query("max_cursor") long j3, @Query("count") int i, @Query("teenager_mode") boolean z, @Query(Scene.SCENE_SERVICE) String str);

    @GET("/webcast/ktv_profit/play_mv/")
    Observable<AbstractC19783912Ly> startPlayMv(@Query("room_id") long j, @Query("song_id") long j2, @Query("singer_id") long j3, @Query("singer_open_id") String str);
}
