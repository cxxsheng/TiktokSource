package com.bytedance.android.livesdk.livead;

import X.C0BVS;
import X.C0BVT;
import X.C12M5;
import X.C2516609mr;
import X.C941030aUE;
import X.C945150aas;
import com.bytedance.android.livehostapi.business.depend.livead.model.StampSensitiveResponse;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.Single;

/* loaded from: classes47.dex */
public interface ILiveMiniAppApi {
    @GET
    Observable<C0BVT> checkMiniappAuthList(@Url String str);

    @GET
    Observable<C941030aUE<StampSensitiveResponse>> checkStamp(@Url String str, @Query("type") Integer num, @Query("text") String str2);

    @FormUrlEncoded
    @POST
    Observable<C941030aUE<C0BVS>> deleteStamp(@Url String str, @Field("room_id") String str2, @Field("stamps") String str3);

    @GET("https://hotsoon.snssdk.com/webcast/stamp/entrance_visiable/")
    Observable<C12M5<C2516609mr>> getEntranceVisiable(@Query("room_id") long j, @Query(Constants.APP_ID) String str);

    @GET
    Observable<C941030aUE<Object>> getStampInfo(@Url String str, @Query("room_id") String str2);

    @FormUrlEncoded
    @POST
    Observable<C941030aUE<Object>> saveStamp(@Url String str, @Field("room_id") String str2, @Field("stamps") String str3);

    @GET
    Observable<C941030aUE<Object>> searchStamp(@Url String str, @Query("type") long j, @Query("keyword") String str2);

    @GET
    Observable<C941030aUE<Object>> selectStamp(@Url String str, @Query("type") long j, @Query("tab_id") String str2, @Query("page") int i, @Query("page_size") int i2);

    @FormUrlEncoded
    @POST
    Observable<C941030aUE<C0BVS>> updateStamp(@Url String str, @Field("room_id") String str2, @Field("type") int i, @Field("stamp_id") String str3, @Field("status") int i2);

    @POST("/webcast/room/upload/image/")
    Single<C941030aUE<C945150aas>> uploadAvatar(@Body TypedOutput typedOutput);
}
