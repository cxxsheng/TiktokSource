package com.bytedance.android.live.liveinteract.revenue.starwish.net;

import X.C12M5;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes51.dex */
public interface StarWishApi {
    @GET("/webcast/linkmic_profit/get_starwish_setting/")
    Observable<C12M5<GetStarWishSettingResponse>> getStarWishSettings(@Query("room_id") long j);

    @POST("/webcast/linkmic_profit/starwish_open/")
    Observable<C12M5<StarWishOpenResponse>> openStarWish(@Query("room_id") long j, @Query("target_score") long j2, @Query("anchor_involved") boolean z);
}
