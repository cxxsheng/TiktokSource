package com.bytedance.android.live.openplatform.impl.miniappanchor.api;

import X.C12M5;
import X.C1471200oHL;
import X.C1473970oLo;
import X.C1475400oO7;
import X.C1475410oO8;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;

/* loaded from: classes25.dex */
public interface MiniAppMemoryApi {
    @GET("/webcast/stamp/memory_ability/status/")
    Observable<C12M5<C1471200oHL>> getMemoryAbility(@Query("room_id") long j, @Query(Constants.APP_ID) String str);

    @GET("/webcast/stamp/memory_ability/get_memory")
    Observable<C12M5<C1473970oLo>> getMemoryData();

    @FormUrlEncoded
    @POST("/webcast/stamp/memory_ability/set_memory/")
    Observable<C12M5<C1475400oO7>> setMemoryData(@Field("cache_data") String str);

    @POST("/webcast/stamp/memory_ability/update_status/")
    Observable<C12M5<C1475410oO8>> updateMemoryAbility(@Query("room_id") long j, @Query("remember_start") int i, @Query("remember_card") int i2, @Query("show_live_data") int i3, @Query("show_important_card") int i4);
}
