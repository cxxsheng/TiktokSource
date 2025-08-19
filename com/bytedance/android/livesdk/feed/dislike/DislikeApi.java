package com.bytedance.android.livesdk.feed.dislike;

import X.C941030aUE;
import com.bytedance.android.live.base.model.live.DislikeResult;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes23.dex */
public interface DislikeApi {
    @GET("/webcast/room/dislike/")
    Observable<C941030aUE<DislikeResult>> dislikeRoom(@Query("id") long j, @Query("owner_uid") String str, @Query("request_id") String str2, @Query("enter_source") String str3, @Query("source") String str4, @Query("log_pb") String str5);

    @GET("/webcast/room/dislike/")
    Observable<C941030aUE<DislikeResult>> dislikeRoomForDouyin(@Query("room_id") long j, @Query("owner_uid") String str, @Query("request_id") String str2, @Query("source") String str3, @Query("enter_from_merge") String str4, @Query("enter_method") String str5);

    @FormUrlEncoded
    @POST("/webcast/openapi/room/dislike/")
    Observable<C941030aUE<DislikeResult>> dislikeRoomSaasLegacy(@Field("id") long j, @Field("owner_uid") String str, @Field("owner_open_id") String str2, @Field("request_id") String str3, @Field("enter_source") String str4, @Field("source") String str5, @Field("log_pb") String str6);

    @FormUrlEncoded
    @POST("/webcast/openapi/room/dislike/")
    Observable<C941030aUE<DislikeResult>> dislikeRoomSaasLegacy(@Field("room_id") long j, @Field("owner_uid") String str, @Field("owner_open_id") String str2, @Field("request_id") String str3, @Field("source") String str4, @Field("enter_from_merge") String str5, @Field("enter_method") String str6, @Field("position_type") int i);
}
