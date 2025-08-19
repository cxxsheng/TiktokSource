package com.bytedance.android.live.liveinteract.revenue.adventure.api;

import X.C12M5;
import X.C2560809tz;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Single;

/* loaded from: classes51.dex */
public interface AdventureApi {
    @GET("/webcast/linkmic_profit/adventure/invite/")
    Single<C12M5<C2560809tz>> invite(@Query("room_id") long j, @Query("to_user_id") long j2, @Query("to_open_id") String str);
}
