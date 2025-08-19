package com.bytedance.android.livesdk.castscreen.api;

import X.C941030aUE;
import com.bytedance.android.livesdk.castscreen.castscreenapi.model.PlayFilterResponse;
import com.bytedance.android.livesdk.castscreen.castscreenapi.model.ProjectionData;
import com.bytedance.android.livesdk.castscreen.castscreenapi.model.PushPcOpenLiveMessageResponse;
import com.bytedance.android.livesdk.castscreen.castscreenapi.model.RelatedPcDevicesData;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes43.dex */
public interface CastScreenEpisodeApi {
    @POST("/webcast/room/pc_pad_play/")
    Observable<PlayFilterResponse> featPadPlay(@Query("room_id") long j, @Query("play_type") long j2);

    @GET("webcast/show/episode/paid/episode_screen/")
    Observable<C941030aUE<Object>> getPaidCastScreenInfo(@Query("episode_id") long j, @Query("is_login") long j2);

    @FormUrlEncoded
    @POST("/webcast/room/pc_play/devices/")
    Observable<RelatedPcDevicesData> getPcDevices(@Query("anchor_id") String str, @Query("is_just_pc_entrance") boolean z, @Field("point_data") String str2);

    @GET("/webcast/room/paid_live_projection/")
    Observable<C941030aUE<ProjectionData>> paidLiveProjection(@Query("room_id") long j);

    @FormUrlEncoded
    @POST("/webcast/room/pc_play/message/push/")
    Observable<PushPcOpenLiveMessageResponse> pushPcPlay(@Query("anchor_id") String str, @Query("web_id") long j, @Field("point_data") String str2);
}
