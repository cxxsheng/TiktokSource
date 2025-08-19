package com.bytedance.android.live.liveinteract.revenue.game.api;

import X.C12M5;
import X.C2558609td;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Single;

/* loaded from: classes51.dex */
public interface LinkMicGameApi {
    @GET("/webcast/linkmic_audience/position_stash_pop/")
    Single<C12M5<C2558609td>> positionStashPop(@Query("room_id") long j, @Query("status") int i);
}
