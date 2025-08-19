package com.bytedance.android.live.broadcastgame.opengame.network;

import X.C12M5;
import X.C1430760nE7;
import X.C1468480oCx;
import X.C1475350oO2;
import X.C1475700oOb;
import X.C1475710oOc;
import X.C1475760oOh;
import X.C1475800oOl;
import X.C1475810oOm;
import X.C2502709kc;
import com.bytedance.android.live.broadcastgame.opengame.network.model.OpenPlatformRespExtra;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;

/* loaded from: classes25.dex */
public interface AudienceGameNetApi {
    @POST("/webcast/openapi/user/collect_app/")
    Observable<ExtraResponse<C2502709kc, OpenPlatformRespExtra>> addToFavorite(@Query(Constants.APP_ID) String str);

    @GET("/webcast/openapi/business/order/gen_id/")
    Observable<C1430760nE7<C1475700oOb, OpenPlatformRespExtra>> createOrderId(@Query(Constants.APP_ID) String str, @Query("room_id") long j);

    @GET("/webcast/openapi/user/collection_status/")
    Observable<C1430760nE7<C1475710oOc, OpenPlatformRespExtra>> getCollectionStatus(@Query(Constants.APP_ID) String str, @Query("room_id") long j);

    @GET("/webcast/stamp/entrance_visiable/")
    Observable<C12M5<C1468480oCx>> getEntranceVisiable(@Query("room_id") long j, @Query("elem_type") long j2, @Query("elem_id") long j3);

    @GET("/webcast/user_interact/entrance_visible_v2/")
    Observable<C12M5<EntranceVisibleResponseV2>> getEntranceVisibleV2(@Query("room_id") long j, @Query("mini_app_id") String str);

    @GET("/webcast/user_interact/entrance_vision/")
    Observable<ExtraResponse<EntranceVisionResponse, OpenPlatformRespExtra>> getEntranceVision(@Query("mini_app_id") String str, @Query("room_id") long j);

    @GET("/webcast/openapi/follow/status/")
    Observable<C1430760nE7<C1475350oO2, OpenPlatformRespExtra>> isFollowAnchor(@Query(Constants.APP_ID) String str, @Query("room_id") long j);

    @FormUrlEncoded
    @POST("/webcast/openapi/business/diamond/pay/")
    Observable<C1430760nE7<C1475760oOh, OpenPlatformRespExtra>> payDiamond(@Query(Constants.APP_ID) String str, @Query("room_id") long j, @Query("order_id") String str2, @Query("diamonds") long j2, @Query("pay_tag") String str3, @Field("tags_extra") String str4);

    @FormUrlEncoded
    @POST("/webcast/openapi/business/order/pay/")
    Observable<C1430760nE7<C1475800oOl, OpenPlatformRespExtra>> payDiamondV3(@Query(Constants.APP_ID) String str, @Query("room_id") long j, @Query("order_id") String str2, @Query("diamonds") long j2, @Query("pay_tag") String str3, @Field("tags_extra") String str4);

    @GET("/webcast/openapi/business/diamond/query/")
    Observable<C1430760nE7<C1475810oOm, OpenPlatformRespExtra>> queryOrderStatus(@Query(Constants.APP_ID) String str, @Query("order_id") String str2, @Query("room_id") long j);

    @POST("/webcast/openapi/channel/send_data_from_audience/")
    Observable<C1430760nE7<Object, OpenPlatformRespExtra>> sendMessageToAnchor(@Query("room_id") long j, @Query(Constants.APP_ID) String str, @Query("data") String str2, @Query(MiPushMessage.KEY_EXTRA) String str3);
}
