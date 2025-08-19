package com.bytedance.android.gamecp.business.api;

import X.AbstractC19782212Lh;
import X.C09Z5;
import X.C19759412Cn;
import X.C2444209bB;
import X.C2469309fE;
import X.C2493009j3;
import X.C2499309k4;
import X.C2501509kQ;
import X.C2507309lM;
import X.C2525909oM;
import X.C2530209p3;
import X.C2531909pK;
import X.C2532109pM;
import X.C2542009qx;
import X.C2545009rR;
import com.bytedance.android.gamecp.business.api.response.GetDownloadResponse;
import com.bytedance.android.gamecp.business.comment.data.CommentDetailData;
import com.bytedance.android.gamecp.business.comment.data.MakeCommentResponse;
import com.bytedance.android.gamecp.business.comment.data.ReplyListResponseData;
import com.bytedance.android.gamecp.business.download.ai.SimplePromoteData;
import com.bytedance.android.gamecp.business.floatwindow.installguide.GetFloatWindowInstallGuideResponse;
import com.bytedance.android.gamecp.business.props.info.BuyGoodsInfo;
import com.bytedance.android.gamecp.business.props.info.GameCPBindRoleListResponse;
import com.bytedance.android.gamecp.business.props.info.PropDetailInfo;
import com.bytedance.android.gamecp.business.props.info.QueryGameAccountInfo;
import com.bytedance.android.gamecp.business.props.info.RecommendPropListInfo;
import com.bytedance.android.gamecp.business.welfare.coupon.api.UserCouponListResponse;
import com.bytedance.android.gamecp.common.model.GetGameIntroduceCardResponse;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.scene.Scene;
import com.coremedia.iso.boxes.AuthorBox;
import com.google.gson.JsonObject;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Unit;

/* loaded from: classes35.dex */
public interface GamePromoteApi {
    @GET("/webcast/gamecp/user/auto_download/check/")
    Observable<JsonObject> autoDownloadCheck(@QueryMap Map<String, String> map);

    @FormUrlEncoded
    @POST("/webcast/gamecp/bind_account/")
    Observable<AbstractC19782212Lh<C2501509kQ>> bindAccountInfo(@Field("game_id") String str, @Field("guid") String str2, @Field("nick_name") String str3, @Field("avatar_icon") String str4, @Field("server_id") Long l, @Field("server_name") String str5, @Field("real_role_id") String str6, @Field("bind_source") String str7);

    @FormUrlEncoded
    @POST("/webcast/gamecp/buy_goods/")
    Observable<AbstractC19782212Lh<BuyGoodsInfo>> buyGoods(@Field("anchor_id") String str, @Field("sku_id") Long l, @Field("room_id") Long l2, @Field("num") Long l3, @Field("prop_type") Long l4, @Field("enter_from") Long l5, @Field("coupon_claim_id") String str2, @Field("coupon_discount_amount") Long l6);

    @GET("/webcast/gamecp/pad/visible_check/")
    Observable<AbstractC19782212Lh<C2499309k4>> checkMiniGamePlayVisible(@Query("ids") List<String> list, @Query("room_id") long j, @Query("anchor_id") long j2, @Query("visible_check_type") int i);

    @FormUrlEncoded
    @POST("/webcast/gamecp/shark_check/")
    Observable<AbstractC19782212Lh<C2532109pM>> checkSharkResult(@Field("event") String str, @Field("game_id") String str2, @Field("download_status") Long l, @Field(Scene.SCENE_SERVICE) Long l2);

    @FormUrlEncoded
    @POST("/webcast/gamecp/delete_evaluation/")
    Observable<C19759412Cn<Unit>> deleteEvaluation(@Field("eval_id") String str);

    @FormUrlEncoded
    @POST("/webcast/gamecp/get_bind_role_list/")
    Observable<AbstractC19782212Lh<GameCPBindRoleListResponse>> fetchAccountList(@Field("game_id") String str);

    @FormUrlEncoded
    @POST("/webcast/gamecp/comment_list/")
    Observable<C19759412Cn<ReplyListResponseData>> fetchReplyList(@FieldMap Map<String, String> map);

    @GET("/webcast/game/stats/get_user_game_tag/")
    Observable<AbstractC19782212Lh<C2469309fE>> fetchUserPortrait(@Query("feature_name") String str, @Query("business_key") String str2, @Query("pub_key") String str3, @Query("business_key_to_item") String str4);

    @GET("/webcast/gamecp/data/get_room_promote_data_for_live_screen/")
    Observable<AbstractC19782212Lh<C2530209p3>> getAnchorFloatBallDownloadData(@Query("room_id") Long l);

    @FormUrlEncoded
    @POST("/webcast/gamecp/game/evaluation_list/")
    Observable<C19759412Cn<CommentDetailData>> getCommentDetailList(@Field("game_id") String str, @Field("order_type") int i, @Field("count") int i2, @Field("offset") int i3, @Field("tag_id") String str2);

    @GET("/webcast/gamecp/user/get_permit_auth_data/")
    Observable<AbstractC19782212Lh<C2507309lM>> getDownloadPlayerRankStatus();

    @GET("/webcast/gamecp/open_platform/get_float_window_install_guide/")
    Observable<AbstractC19782212Lh<GetFloatWindowInstallGuideResponse>> getFloatWindowInstallGuideInfo(@Query("harmony_os_version") String str, @Query("is_pure_mode_open") Boolean bool, @Query("is_pure_enhanced_mode_open") Boolean bool2, @Query("game_id") String str2, @Query("promote_ins_id") String str3, @Query("package_size") Long l);

    @GET("/webcast/gamecp/open_platform/get_float_window_install_guide/")
    Observable<AbstractC19782212Lh<GetFloatWindowInstallGuideResponse>> getFloatWindowInstallGuideInfoOnly(@Query("harmony_os_version") String str, @Query("is_pure_mode_open") Boolean bool, @Query("is_pure_enhanced_mode_open") Boolean bool2);

    @GET("/webcast/gamecp/open_platform/get_download/")
    Observable<AbstractC19782212Lh<GetDownloadResponse>> getGameDownloadInfo(@Query(Scene.SCENE_SERVICE) Integer num, @Query("unified_game_id") String str, @Query("author_id") String str2, @Query("item_id") String str3, @Query("click_id") String str4, @Query("req_id") String str5, @Query("enter_from") String str6, @Query("is_two_part_reserve") Boolean bool, @Query("ad_traffic_extra") String str7, @Query("promote_instance_id") String str8, @Query("download_pkg_type") int i, @Query(MiPushMessage.KEY_EXTRA) String str9, @Query("local_apk_md5") String str10, @Query("local_apk_version_code") Integer num2);

    @GET("/webcast/gamecp/imageX/get_imageX_token/")
    Observable<AbstractC19782212Lh<C2545009rR>> getImageXToken();

    @GET("/webcast/gamecp/game/introduce_card/")
    Observable<AbstractC19782212Lh<GetGameIntroduceCardResponse>> getIntroduceCardById(@Query("room_id") String str, @Query("game_id") String str2, @Query("anchor_id") String str3);

    @GET("/webcast/gameplay/minigame/get_launch_info/")
    Observable<AbstractC19782212Lh<C2493009j3>> getMiniGameLaunchInfo(@Query(Scene.SCENE_SERVICE) int i, @Query("unified_game_id") String str);

    @FormUrlEncoded
    @POST("/webcast/gamecp/user/prop_detail/")
    Observable<AbstractC19782212Lh<PropDetailInfo>> getPropDetail(@Field("anchor_id") String str, @Field("prop_id") String str2, @Field("room_id") Long l, @Field("game_id") String str3, @Field("place_channel") Long l2);

    @FormUrlEncoded
    @POST("/webcast/gamecp/user/game_props/")
    Observable<AbstractC19782212Lh<RecommendPropListInfo>> getPropList(@Field("anchor_id") Long l, @Field("room_id") Long l2, @Field("game_id") String str);

    @GET("/webcast/gamecp/user/get_game_prop_data_auth/")
    Observable<AbstractC19782212Lh<C2507309lM>> getPropPlayerRankStatus();

    @Deprecated(message = "智能讲解的游戏列表已改为从进房接口的 toolbar_data 中获取，后续删除")
    @GET("/webcast/gamecp/user/simple_anchor_promotions/")
    Observable<AbstractC19782212Lh<SimplePromoteData>> getSimpleAnchorPromoteList(@Query("anchor_id") String str);

    @GET("/webcast/gamecp/coupon/user_coupons/")
    Observable<AbstractC19782212Lh<UserCouponListResponse>> getUserCouponList(@Query("room_id") Long l, @Query("anchor_id") String str, @Query("game_id") String str2, @Query("need_valid") boolean z, @Query("use_scene") Long l2, @Query("before_coupon_prices") String str3, @Query("only_default") Boolean bool);

    @GET("/webcast/gamecp/ecom_schema/")
    Observable<AbstractC19782212Lh<C2444209bB>> getWalletSchema(@Query("page") String str, @Query("params") String str2);

    @FormUrlEncoded
    @POST("/webcast/gamecp/gift/platform/receive/")
    Observable<AbstractC19782212Lh<C09Z5>> giftAutoReceive(@Field("game_id") String str, @Field(Scene.SCENE_SERVICE) Integer num, @Field("promote_instance_id") String str2, @Field("try_receive_one") boolean z);

    @FormUrlEncoded
    @POST("/webcast/gamecp/like_action/")
    Observable<C19759412Cn<Unit>> likeCommentRequest(@FieldMap Map<String, String> map);

    @FormUrlEncoded
    @POST("/webcast/gamecp/user/download_action/")
    Observable<AbstractC19782212Lh<Object>> logDownloadAction(@FieldMap Map<String, String> map);

    @FormUrlEncoded
    @POST("/webcast/gamecp/make_comment/")
    Observable<C19759412Cn<MakeCommentResponse>> makeComment(@Field("game_id") String str, @Field("score") Double d, @Field(MiPushMessage.KEY_CONTENT) String str2, @Field("submit_time") Long l, @Field("image_list") String str3, @Field("device_series") String str4, @Field("comment_source_info") String str5);

    @FormUrlEncoded
    @POST("/webcast/gamecp/make_reply/")
    Observable<C19759412Cn<C2531909pK>> makeReply(@FieldMap Map<String, String> map);

    @FormUrlEncoded
    @POST("/webcast/gamecp/make_score_comment/")
    Observable<AbstractC19782212Lh<C2542009qx>> makeScoreComment(@Field("game_id") String str, @Field("score") Double d, @Field("submit_time") Long l, @Field("evaluation_id") String str2);

    @FormUrlEncoded
    @POST("/webcast/gamecp/get_gamecp_user_info_by_guid/")
    Observable<AbstractC19782212Lh<QueryGameAccountInfo>> queryAccountInfo(@Field("game_id") String str, @Field("guid") String str2);

    @GET("/webcast/wallet_content_trade_api/get_game_item_pay_result/")
    Observable<AbstractC19782212Lh<C2525909oM>> queryOrderState(@Query("order_id") String str);

    @FormUrlEncoded
    @POST("/webcast/game/reserve/send_game_download_finish_push/")
    Observable<AbstractC19782212Lh<Object>> reportBackgroundInstallIntercept(@Field("unified_game_id") String str, @Field("download_finish_timestamp") Long l);

    @FormUrlEncoded
    @POST("/webcast/gamecp/data/report_install_error/")
    Observable<AbstractC19782212Lh<Object>> reportInstallFailStatus(@Field("game_id") String str, @Field(Scene.SCENE_SERVICE) long j, @Field("room_id") String str2, @Field("video_id") String str3, @Field("anchor_id") long j2, @Field("push_type") int i, @Field(Constants.PACKAGE_NAME) String str4);

    @FormUrlEncoded
    @POST("/webcast/gamecp/user/set_permit_auth_data/")
    Observable<AbstractC19782212Lh<Object>> setDownloadPlayerRankStatus(@Field(AuthorBox.TYPE) int i, @Field("platform") int i2);

    @FormUrlEncoded
    @POST("/webcast/gamecp/user/set_game_prop_data_auth/")
    Observable<AbstractC19782212Lh<Object>> setPropPlayerRankStatus(@Field(AuthorBox.TYPE) int i, @Field("platform") int i2);

    @FormUrlEncoded
    @POST("/webcast/gamecp/game/app_download_status/")
    Observable<AbstractC19782212Lh<Object>> updateDownloadStatus(@Field("game_id") String str, @Field("game_name") String str2, @Field("anchor_id") String str3, @Field("status") int i, @Field("platform") int i2, @Field(Scene.SCENE_SERVICE) int i3, @Field("room_id") String str4, @Field("video_id") String str5, @Field("biz_type") int i4, @Field("enter_from") String str6, @Field("reserve_id") String str7, @Field("promote_instance_id") String str8, @Field(Constants.PACKAGE_NAME) String str9);
}
