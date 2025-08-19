package com.bytedance.android.live.profit.scoreboard;

import X.C12M5;
import com.bytedance.android.live.profit.scoreboard.dto.GameRoundStartResponse;
import com.bytedance.android.live.profit.scoreboard.dto.GetCounterConfigResponse;
import com.bytedance.android.live.profit.scoreboard.dto.GetCounterInfoResponse;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Single;
import kotlin.Unit;

/* loaded from: classes39.dex */
public interface ScoreboardApi {
    @GET("/webcast/openapi/tool/round/accept/")
    Single<C12M5<Unit>> gameRoundAccept(@Query(Constants.APP_ID) String str, @Query("room_id") long j, @Query("round_id") long j2, @Query("accept") boolean z);

    @GET("/webcast/openapi/tool/round/ready/")
    Single<C12M5<Unit>> gameRoundReady(@Query(Constants.APP_ID) String str, @Query("room_id") long j, @Query("round_id") long j2);

    @GET("/webcast/openapi/tool/round/start/")
    Single<C12M5<GameRoundStartResponse>> gameRoundStart(@Query(Constants.APP_ID) String str, @Query("room_id") long j, @Query("other_room_id") long j2, @Query("duration") long j3, @Query("counter_settings") String str2, @Query("prev_round_id") long j4);

    @GET("/webcast/openapi/tool/counter/config/")
    Single<C12M5<GetCounterConfigResponse>> getCounterConfig(@Query(Constants.APP_ID) String str, @Query("room_id") long j);

    @GET("/webcast/openapi/tool/counter/info/")
    Single<C12M5<GetCounterInfoResponse>> getCounterInfo(@Query(Constants.APP_ID) String str, @Query("room_id") long j, @Query("counter_id") long j2);
}
