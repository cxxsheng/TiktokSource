package com.bytedance.android.live.profile.repository;

import X.C0AI0;
import X.C12M5;
import X.C1430760nE7;
import X.C264480AHz;
import X.C941030aUE;
import com.bytedance.android.live.base.model.user.MyLiveTabData;
import com.bytedance.android.live.base.model.user.UserProfileDataResp;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.scene.Scene;
import io.reactivex.Single;
import java.util.Map;

/* loaded from: classes16.dex */
public interface NewProfileApi {
    @GET("/webcast/user/setting/")
    Single<C941030aUE<C264480AHz>> getSetting(@Query("sec_target_uid") String str, @Query("room_id") long j, @Query("anchor_id") long j2);

    @GET
    Single<C1430760nE7<UserProfileDataResp, UserProfileDataResp.UserProfileExtra>> mockQuery(@Url String str, @Query("codeID") String str2);

    @POST("/webcast/openapi/user/setting/")
    Single<C941030aUE<C0AI0>> postOpenSetting(@Query("user_id") long j, @Query("has_profile_style") long j2, @Query("profile_style") long j3, @Query("has_profile_style_smart_switch") long j4, @Query("profile_style_smart_switch") long j5);

    @POST("/webcast/user/setting/")
    Single<C941030aUE<C0AI0>> postSetting(@Query("user_id") long j, @Query("has_profile_style") long j2, @Query("profile_style") long j3, @Query("has_profile_style_smart_switch") long j4, @Query("profile_style_smart_switch") long j5);

    @FormUrlEncoded
    @POST("/webcast/user/setting/")
    Single<C941030aUE<C0AI0>> postSetting(@Field("user_id") long j, @Field("has_profile_style") long j2, @Field("profile_style") long j3, @Field("room_id") long j4, @Field("anchor_id") long j5, @Field("has_user_gift_switch") long j6, @Field("user_gift_switch") long j7);

    @GET("/webcast/user/setting/")
    Single<C12M5<C0AI0>> queryAnchorStickerStatus(@Query("sec_target_uid") String str, @Query("anchor_id") long j, @Query(Scene.SCENE_SERVICE) String str2);

    @GET("/webcast/user/setting/")
    Single<C12M5<C0AI0>> queryAnchorStickerStatusForSaas(@Query("anchor_open_id") String str, @Query("target_open_id") String str2, @Query(Scene.SCENE_SERVICE) String str3);

    @GET("/webcast/user/my_live_tab/")
    Single<C12M5<MyLiveTabData>> queryMoreTabsInfo(@Query("biz_name") String str, @Query("query_index") long j);

    @GET("/webcast/user/my_live/")
    Single<C1430760nE7<UserProfileDataResp, UserProfileDataResp.UserProfileExtra>> queryMyLiveProfile(@Query("sec_target_uid") String str, @Query("sec_anchor_id") String str2, @Query("current_room_id") long j, @Query("target_identity") long j2, @Query("target_display_role") int i, @Query("msg_id") long j3, @Query("user_scene") int i2, @Query("has_profile_style") long j4, @Query("profile_style") int i3, @Query("view_key") String str3, @Query("has_smart_switch") long j5, @Query("smart_switch") long j6, @Query("special_scene") long j7, @Query("shop_entrance_product_ids") String str4, @Query("optimize_identity") long j8, @Query("ecom_dsl_identity") long j9, @Query("click_source") String str5, @QueryMap Map<String, Object> map, @Query("is_my_live") boolean z);

    @GET("/webcast/openapi/user/profile/preload/")
    Single<C1430760nE7<UserProfileDataResp, UserProfileDataResp.UserProfileExtra>> queryOpenPreloadProfile(@Query("target_uid") long j, @Query("sec_target_uid") String str, @Query("anchor_id") long j2, @Query("sec_anchor_id") String str2, @Query("current_room_id") long j3, @Query("user_id") long j4, @Query("target_identity") long j5, @Query("target_display_role") int i, @Query("msg_id") long j6, @Query("user_scene") int i2, @Query("has_profile_style") long j7, @Query("profile_style") int i3, @Query("view_key") String str3, @Query("has_smart_switch") long j8, @Query("smart_switch") long j9, @Query("special_scene") long j10, @Query("shop_entrance_product_ids") String str4, @Query("optimize_identity") long j11, @Query("ecom_dsl_identity") long j12, @Query("click_source") String str5, @Query("is_my_live") boolean z);

    @GET("/webcast/openapi/v2/user/profile/")
    Single<C1430760nE7<UserProfileDataResp, UserProfileDataResp.UserProfileExtra>> queryOpenProfile(@Query("sec_target_uid") String str, @Query("sec_anchor_id") String str2, @Query("current_room_id") long j, @Query("target_identity") long j2, @Query("target_display_role") int i, @Query("msg_id") long j3, @Query("user_scene") int i2, @Query("has_profile_style") long j4, @Query("profile_style") int i3, @Query("view_key") String str3, @Query("has_smart_switch") long j5, @Query("smart_switch") long j6, @Query("special_scene") long j7, @Query("shop_entrance_product_ids") String str4, @Query("optimize_identity") long j8, @Query("ecom_dsl_identity") long j9, @Query("click_source") String str5, @QueryMap Map<String, Object> map, @Query("is_my_live") boolean z);

    @GET("/webcast/user/profile/preload/")
    Single<C1430760nE7<UserProfileDataResp, UserProfileDataResp.UserProfileExtra>> queryPreloadProfile(@Query("target_uid") long j, @Query("sec_target_uid") String str, @Query("anchor_id") long j2, @Query("sec_anchor_id") String str2, @Query("current_room_id") long j3, @Query("user_id") long j4, @Query("target_identity") long j5, @Query("target_display_role") int i, @Query("msg_id") long j6, @Query("user_scene") int i2, @Query("has_profile_style") long j7, @Query("profile_style") int i3, @Query("view_key") String str3, @Query("has_smart_switch") long j8, @Query("smart_switch") long j9, @Query("special_scene") long j10, @Query("shop_entrance_product_ids") String str4, @Query("optimize_identity") long j11, @Query("ecom_dsl_identity") long j12, @Query("click_source") String str5, @Query("is_my_live") boolean z);

    @GET("/webcast/user/profile/")
    Single<C1430760nE7<UserProfileDataResp, UserProfileDataResp.UserProfileExtra>> queryProfile(@Query("sec_target_uid") String str, @Query("sec_anchor_id") String str2, @Query("current_room_id") long j, @Query("target_identity") long j2, @Query("target_display_role") int i, @Query("msg_id") long j3, @Query("user_scene") int i2, @Query("has_profile_style") long j4, @Query("profile_style") int i3, @Query("view_key") String str3, @Query("has_smart_switch") long j5, @Query("smart_switch") long j6, @Query("special_scene") long j7, @Query("shop_entrance_product_ids") String str4, @Query("optimize_identity") long j8, @Query("ecom_dsl_identity") long j9, @Query("click_source") String str5, @QueryMap Map<String, Object> map, @Query("is_my_live") boolean z);

    @FormUrlEncoded
    @POST("/webcast/user/setting/")
    Single<C941030aUE<C0AI0>> updateAnchorUserRelationSwitch(@Field("user_id") long j, @Field("room_id") long j2, @Field("anchor_id") long j3, @Field("has_anchor_user_relation_switch") long j4, @Field("anchor_user_relation_switch") long j5);

    @POST("/webcast/user/setting/")
    Single<C12M5<C0AI0>> uploadAnchorStickerStatus(@Query("anchor_id") long j, @Query("has_face_gift_switch") long j2, @Query("face_gift_switch") long j3, @Query(Scene.SCENE_SERVICE) String str);

    @POST("/webcast/user/setting/")
    Single<C12M5<C0AI0>> uploadAnchorStickerStatusForSaas(@Query("anchor_open_id") String str, @Query("has_face_gift_switch") long j, @Query("face_gift_switch") long j2, @Query(Scene.SCENE_SERVICE) String str2);
}
