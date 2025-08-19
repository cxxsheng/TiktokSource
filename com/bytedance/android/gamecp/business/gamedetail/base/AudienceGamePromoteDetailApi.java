package com.bytedance.android.gamecp.business.gamedetail.base;

import X.AbstractC19782212Lh;
import X.AbstractC19782412Lj;
import X.C19759412Cn;
import com.bytedance.android.gamecp.business.gamedetail.base.model.AcquireBetaTestQualificationResponse;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import com.google.gson.JsonObject;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;

/* loaded from: classes35.dex */
public interface AudienceGamePromoteDetailApi {
    @FormUrlEncoded
    @POST("/webcast/game/reserve/acquire_beta_test_qualification/")
    Observable<AbstractC19782212Lh<AcquireBetaTestQualificationResponse>> acquireBetaTestQualification(@Field("game_id") String str, @Field("plan_id") String str2);

    @FormUrlEncoded
    @POST("/webcast/gamecp/user/reserve/cancel/")
    Observable<AbstractC19782412Lj> cancelOrderGame(@Field("game_id") String str, @Field("traffic_source") String str2, @Field("is_ad") Integer num, @Field("ad_id") String str3, @Field("creative_id") String str4, @Field("enter_method") String str5, @Field("session_id") String str6, @Field("reserve_type") int i, @Field("reserve_version_num") String str7, @Field(MiPushMessage.KEY_EXTRA) String str8);

    @GET("/webcast/game/detail/fetch/")
    Observable<C19759412Cn<Object>> fetchGamePromoteDetail(@Query("game_id") String str, @Query(Scene.SCENE_SERVICE) String str2, @Query("promoter_id") String str3, @Query("room_id") String str4, @Query("video_id") Long l, @Query("enter_from") String str5, @Query("launch_from") String str6, @Query("enter_directly") Integer num, @Query("location") String str7, @Query("promoter_open_id") String str8, @Query("forwarder_open_id") String str9, @Query("attribution_id") String str10, @Query("biz_type") Integer num2, @Query("biz_id") String str11, @Query("biz_mode") Integer num3, @Query("component_criteria") ComponentCriteria componentCriteria, @Query("promote_instance_id") String str12, @Query(MiPushMessage.KEY_EXTRA) String str13, @Query("page_id") String str14, @Query("is_preload") String str15, @Query("local_apk_md5") String str16);

    @FormUrlEncoded
    @POST("/webcast/gamecp/user/reserve/")
    Observable<C19759412Cn<JsonObject>> orderGame(@Field("game_id") String str, @Field("anchor_id") String str2, @Field("room_id") long j, @Field("user_nick_name") String str3, @Field("video_id") Long l, @Field(Scene.SCENE_SERVICE) long j2, @Field("sub_scene") String str4, @Field("traffic_source") String str5, @Field("is_ad") Integer num, @Field("ad_id") String str6, @Field("creative_id") String str7, @Field("enter_method") String str8, @Field("session_id") String str9, @Field("promote_instance_id") String str10, @Field("reserve_type") int i, @Field("reserve_version_num") String str11, @Field(MiPushMessage.KEY_EXTRA) String str12);

    @FormUrlEncoded
    @POST("/webcast/gamecp/user/auto_download/")
    Observable<AbstractC19782412Lj> setAutoDownload(@Field("game_id") String str, @Field("reserve_type") int i, @Field("reserve_version_num") String str2);
}
