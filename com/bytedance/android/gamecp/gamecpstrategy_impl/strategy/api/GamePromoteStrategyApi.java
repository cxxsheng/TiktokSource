package com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.api;

import X.AbstractC19782412Lj;
import X.C19759412Cn;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GetGameFeedResponse;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes35.dex */
public interface GamePromoteStrategyApi {
    @GET("/webcast/game/distribute/get_feed/")
    Observable<C19759412Cn<GetGameFeedResponse>> getGameFeed(@Query("unified_game_id") String str, @Query("tab_id") String str2, @Query("last_video_offset") Integer num, @Query("last_live_offset") Integer num2, @Query("count") Integer num3, @Query("feed_scene") Integer num4, @Query("enter_source") Integer num5);

    @FormUrlEncoded
    @POST("/webcast/game/recall/impression_report/")
    Observable<AbstractC19782412Lj> reportStrategy(@Field("report_type") Integer num, @Field("content_type") int i, @Field("channel_id") String str, @Field("item_ids") String str2);
}
