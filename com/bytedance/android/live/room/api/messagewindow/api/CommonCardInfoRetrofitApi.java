package com.bytedance.android.live.room.api.messagewindow.api;

import com.bytedance.android.live.room.api.messagewindow.model.CommonCardResponse;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes51.dex */
public interface CommonCardInfoRetrofitApi {
    @GET("/webcast/room/common_card/")
    Observable<CommonCardResponse> queryCommonCardInfo(@Query("room_id") long j, @Query("enter_source") String str, @Query("enter_schema_params") String str2, @Query("action_source") int i);
}
