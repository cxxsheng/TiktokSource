package com.bytedance.android.live.liveinteract.plantform.api;

import X.AbstractC19783912Ly;
import X.C0BYR;
import X.C12M5;
import X.C941030aUE;
import com.bytedance.android.live.liveinteract.plantform.model.GetInfoBeforeAddPriceResponse;
import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.android.livesdk.chatroom.interact.model.ILinkMultiInviteResponse;
import com.bytedance.android.livesdk.chatroom.model.EnlargeGuestCloseResponse;
import com.bytedance.android.livesdk.chatroom.model.IApplyResult;
import com.bytedance.android.livesdk.chatroom.model.IEnlargeGuestInviteResponse;
import com.bytedance.android.livesdk.chatroom.model.IEnlargeGuestReplyResponse;
import com.bytedance.android.livesdk.chatroom.model.IInteractEntranceResponse;
import com.bytedance.android.livesdk.chatroom.model.IInteractListResponse;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSettingResponse;
import com.bytedance.android.livesdk.chatroom.model.IPrepareApplyResult;
import com.bytedance.android.livesdk.chatroom.model.IUpdatePerformerResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.IAudienceLinkReplyResult;
import com.bytedance.android.livesdk.chatroom.model.interact.IGetLatestInteractResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.IGetUserWaitingRankResult;
import com.bytedance.android.livesdk.chatroom.model.interact.IShowGuidelineResponse;
import com.bytedance.android.livesdk.link.model.bridge.ILinkInviteResultBridge;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.scene.Scene;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.Map;

/* loaded from: classes52.dex */
public interface LinkAudienceApi {
    @GET("/webcast/linkmic_audience/enlarge_guest_settings_update/")
    Single<AbstractC19783912Ly> UpdateEnlargeGuestSettings(@Query("room_id") long j, @QueryMap Map<String, Object> map);

    @FormUrlEncoded
    @PbRequest("linkmic_audience")
    @POST("/webcast/linkmic_audience/apply/")
    Single<C12M5<IApplyResult>> apply(@Field("room_id") long j, @Field("anchor_id") String str, @Field("anchor_open_id") String str2, @FieldMap Map<String, String> map);

    @FormUrlEncoded
    @PbRequest("linkmic_audience")
    @POST("/webcast/linkmic_audience/apply_callback/")
    Observable<AbstractC19783912Ly> applyCallbackReq(@Field("room_id") long j, @Field("callback_type") int i);

    @PbRequest("linkmic_audience")
    @POST("/webcast/linkmic_audience/enlarge_guest/close/")
    Single<C12M5<EnlargeGuestCloseResponse>> closeCPosition(@Query("room_id") long j, @Query("kickout_uids_str") String str, @Query("kickout_open_ids_str") String str2);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/interact_entrance/")
    Observable<C12M5<IInteractEntranceResponse>> fetchInteractEntrances(@Query("room_id") long j);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/interact_entrance/")
    Observable<C12M5<IInteractEntranceResponse>> fetchInteractEntrances(@Query("room_id") long j, @Query("to_user_id") long j2, @Query("to_open_id") String str);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/get_audience_settings/")
    Single<C12M5<ILinkmicAudienceSettingResponse>> getAudienceSettings(@Query("keys") String str, @Query("room_id") long j);

    @GET("/webcast/linkmic_profit/get_info_before_add_price/")
    Single<C12M5<GetInfoBeforeAddPriceResponse>> getInfoBeforeAddPrice(@Query("room_id") long j, @Query("mode") int i, @Query("expected_add_price_value") long j2);

    @GET("/webcast/linkmic_audience/get_latest_interact/")
    Single<C12M5<IGetLatestInteractResponse>> getLatestInteract(@Query("room_id") long j);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/get_user_waiting_offset/")
    Single<C12M5<IGetUserWaitingRankResult>> getUserWaitingRankPosition(@Query("room_id") long j, @Query("linker_id") long j2, @Query(Scene.SCENE_SERVICE) int i, @Query("type") int i2);

    @GET("/webcast/linkmic_profit/normal_paid_linkmic_add_price/")
    Single<AbstractC19783912Ly> increasePriceApply(@Query("room_id") long j, @Query("add_price_value") long j2, @Query("mode") int i, @Query("now_paid_amount") long j3);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/interact_list/")
    Single<C12M5<IInteractListResponse>> interactList(@Query("room_id") long j);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/invite/")
    Observable<C12M5<ILinkInviteResultBridge>> invite(@Query("room_id") long j, @Query("sec_to_user_id") String str, @Query("layout") int i, @Query("position") int i2, @Query("teamfight_team_id") int i3, @Query("msg_board_item_id") long j2);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/invite/")
    Observable<C12M5<ILinkMultiInviteResponse>> invite(@Query("room_id") long j, @Query("sec_to_user_id") String str, @Query("to_user_id_list") String str2, @Query("layout") int i, @Query("position") int i2, @Query("is_quick_invite") int i3, @Query("teamfight_team_id") int i4, @Query("msg_board_item_id") long j2, @Query("invite_source") int i5);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/invite/")
    Observable<C12M5<ILinkInviteResultBridge>> invite(@Query("room_id") long j, @Query("sec_to_user_id") String str, @Query("to_user_id") String str2, @Query("layout") int i, @Query("position") int i2, @Query("teamfight_team_id") int i3, @Query("msg_board_item_id") long j2);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/invite/")
    Observable<C12M5<ILinkMultiInviteResponse>> invite(@Query("room_id") long j, @Query("to_user_id") String str, @Query("to_open_id") String str2, @Query("to_user_id_list") String str3, @Query("to_open_id_list") String str4, @Query("layout") int i, @Query("position") int i2, @Query("is_quick_invite") int i3, @Query("teamfight_team_id") int i4, @Query("msg_board_item_id") long j2, @Query("invite_source") int i5);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/notify_join_rtc/")
    Single<AbstractC19783912Ly> notifyJoinRtc(@Query("room_id") long j, @Query("token") String str);

    @FormUrlEncoded
    @PbRequest("linkmic_audience")
    @POST("/webcast/linkmic_audience/prepare_apply/")
    Single<C12M5<IPrepareApplyResult>> prepareApply(@Field("room_id") long j, @Field("guest_supported_vendor") int i, @Field("link_type") int i2, @Field("silence_status") int i3);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/cancel_prepare_apply/")
    Single<AbstractC19783912Ly> prepareApplyCancel(@Query("room_id") long j);

    @GET("/webcast/linkmic_audience/prepare_reply")
    Single<AbstractC19783912Ly> prepareReply(@Query("room_id") long j, @Query("to_user_id") long j2, @Query("to_open_id") String str, @Query("reply_type") int i);

    @GET("/webcast/linkmic_audience/reject_unsilence/")
    Single<AbstractC19783912Ly> rejectUnsilence(@Query("room_id") long j, @Query("to_user_id") long j2, @Query("to_open_id") String str);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/reply/")
    Observable<C12M5<IAudienceLinkReplyResult>> reply(@Query("room_id") long j, @Query("sec_to_user_id") String str, @Query("reply_type") int i, @Query("layout") int i2, @Query("link_type") int i3, @Query("user_distribution_source") String str2);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/reply/")
    Observable<C12M5<IAudienceLinkReplyResult>> reply(@Query("room_id") long j, @Query("sec_to_user_id") String str, @Query("to_user_id") String str2, @Query("to_open_id") String str3, @Query("reply_type") int i, @Query("layout") int i2, @Query("link_type") int i3, @Query("user_distribution_source") String str4);

    @PbRequest("linkmic_audience")
    @POST("/webcast/linkmic_audience/enlarge_guest/reply/")
    Single<C12M5<IEnlargeGuestReplyResponse>> replyCPosition(@Query("room_id") long j, @Query("to_user_id") long j2, @Query("to_openid") String str, @Query("reply_type") int i);

    @PbRequest("linkmic_audience")
    @POST("/webcast/linkmic_audience/enlarge_guest/invite/")
    Single<C12M5<IEnlargeGuestInviteResponse>> setCPosition(@Query("room_id") long j, @Query("to_user_id") long j2, @Query("to_openid") String str, @Query("invite_type") int i, @Query("to_enlarge_pos") long j3);

    @FormUrlEncoded
    @POST("/webcast/linkmic_audience/show_guideline/")
    Single<C12M5<IShowGuidelineResponse>> showApplyPopupSuccess(@Field("room_id") long j, @Field("guideline_type") long j2);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/update_application_reason/")
    Single<AbstractC19783912Ly> updateApplyReason(@Query("room_id") long j, @Query(Scene.SCENE_SERVICE) int i, @Query("type") int i2, @Query(MiPushCommandMessage.KEY_REASON) String str);

    @FormUrlEncoded
    @PbRequest("linkmic_audience")
    @POST("/webcast/linkmic_audience/update_audience_settings/")
    Single<AbstractC19783912Ly> updateAudienceSettings(@Field("room_id") long j, @Field("settings") String str);

    @GET("/webcast/linkmic_profit/update_paid_queue_settings/")
    Single<C941030aUE<C0BYR>> updatePaidQueueSettings(@Query("room_id") long j, @Query("open") boolean z);

    @FormUrlEncoded
    @POST("/webcast/linkmic_profit/themed_competition/update_performer/")
    Single<C12M5<IUpdatePerformerResponse>> updatePerformer(@Field("room_id") long j, @Field("performer_user_id") long j2, @Field("performer_open_id") String str, @Field("update_type") int i);
}
