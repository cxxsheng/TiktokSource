package com.bytedance.android.live.openplatform.impl.miniappcommon.api;

import X.C12M5;
import X.C2503709km;
import com.bytedance.android.live.openplatform.impl.miniappcommon.api.response.GetShelfInfoResponse;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;

/* loaded from: classes25.dex */
public interface MiniAppEntranceApi {
    @GET("/webcast/microapp/shelf/info/")
    Observable<C12M5<GetShelfInfoResponse>> getShelfInfo(@Query("room_id") long j, @Query("client_extra") String str);

    @FormUrlEncoded
    @POST("/webcast/microapp/shelf/visit")
    Observable<C12M5<C2503709km>> visitShelf(@Field("room_id") long j, @Field(Constants.APP_ID) String str, @Field("card_id") long j2, @Field("type") int i, @Field("ctime") long j3, @Field("uid") String str2);
}
