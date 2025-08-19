package com.bytedance.android.live.broadcastgame.h5;

import X.C12M5;
import X.C2526409oR;
import X.C2526609oT;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Single;

/* loaded from: classes51.dex */
public interface LinkMicGameApi {
    @GET("/webcast/linkmic_profit/game_start/")
    Single<C12M5<C2526409oR>> startgame(@Query("room_id") long j, @Query("game_id") String str, @Query("game_category") String str2, @Query("public_stream_type") int i, @Query("running_type") int i2);

    @GET("/webcast/linkmic_profit/game_stop/")
    Single<C12M5<C2526609oT>> stopGame(@Query("room_id") long j, @Query("game_id") String str, @Query("game_category") String str2);
}
