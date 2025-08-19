package com.bytedance.android.livesdk.live.api;

import X.C941030aUE;
import com.bytedance.android.live.base.model.live.DislikeResult;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.Url;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.Observable;

/* loaded from: classes23.dex */
public interface DislikeApi {
    @GET("/webcast/room/dislike/")
    Observable<C941030aUE<DislikeResult>> dislikeRoom(@Query("id") long j, @Query("owner_uid") String str, @Query("request_id") String str2, @Query("enter_source") String str3, @Query("source") String str4, @Query("log_pb") String str5);

    @FormUrlEncoded
    @POST
    Observable<C941030aUE<String>> dislikeRoomForAwemeRawData(@Url String str, @Field("room_id") long j, @Field("owner_uid") long j2, @Field("request_id") String str2, @Field("source") String str3, @Field("enter_from_merge") String str4, @Field("enter_method") String str5, @Field("ad_id") String str6, @Field("creative_id") String str7, @Field("log_extra") String str8, @Field("tag") String str9, @Field("dislike_ad_type") String str10);

    @FormUrlEncoded
    @POST
    Observable<C941030aUE<String>> dislikeRoomForAwemeRawDataWithReason(@Url String str, @Field("room_id") long j, @Field("owner_uid") long j2, @Field("request_id") String str2, @Field("source") String str3, @Field("enter_from_merge") String str4, @Field("enter_method") String str5, @Field("ad_id") String str6, @Field("creative_id") String str7, @Field("log_extra") String str8, @Field("tag") String str9, @Field("dislike_ad_type") String str10, @Field(MiPushCommandMessage.KEY_REASON) int i);

    @GET("/webcast/room/dislike/")
    Observable<C941030aUE<DislikeResult>> dislikeRoomForDouyin(@Query("room_id") long j, @Query("owner_uid") long j2, @Query("request_id") String str, @Query("source") String str2, @Query("enter_from_merge") String str3, @Query("enter_method") String str4, @Query("ad_id") String str5, @Query("creative_id") String str6, @Query("log_extra") String str7, @Query("tag") String str8, @Query("enter_preview_time") long j3, @Query("enter_room_time") long j4);

    @GET("/webcast/room/dislike/")
    Observable<C941030aUE<DislikeResult>> dislikeRoomForDouyinWithMultiReason(@Query("room_id") long j, @Query("owner_uid") long j2, @Query("request_id") String str, @Query("source") String str2, @Query("enter_from_merge") String str3, @Query("enter_method") String str4, @Query("ad_id") String str5, @Query("creative_id") String str6, @Query("log_extra") String str7, @Query("tag") String str8, @Query("multi_reason") String str9, @Query("enter_preview_time") long j3, @Query("enter_room_time") long j4);

    @GET("/webcast/room/dislike/")
    Observable<C941030aUE<DislikeResult>> dislikeRoomForDouyinWithReason(@Query("room_id") long j, @Query("owner_uid") long j2, @Query("request_id") String str, @Query("source") String str2, @Query("enter_from_merge") String str3, @Query("enter_method") String str4, @Query("ad_id") String str5, @Query("creative_id") String str6, @Query("log_extra") String str7, @Query("tag") String str8, @Query(MiPushCommandMessage.KEY_REASON) int i, @Query("enter_preview_time") long j3, @Query("enter_room_time") long j4);

    @FormUrlEncoded
    @POST("/webcast/room/dislike/")
    Observable<C941030aUE<DislikeResult>> dislikeRoomForSaaS(@Query("room_id") long j, @Query("owner_open_id") String str, @Query("request_id") String str2, @Query("source") String str3, @Query("enter_from_merge") String str4, @Query("enter_method") String str5, @Field("ad_id") String str6, @Field("creative_id") String str7, @Field("log_extra") String str8, @Field("tag") String str9, @Query("position_type") int i);

    @GET("/webcast/show/dislike/")
    Observable<C941030aUE<Void>> dislikeShow(@Query("episode_id") long j);
}
