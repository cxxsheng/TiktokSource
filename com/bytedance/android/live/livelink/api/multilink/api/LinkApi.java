package com.bytedance.android.live.livelink.api.multilink.api;

import X.AbstractC19783912Ly;
import X.C12M5;
import com.bytedance.android.livesdk.chatroom.model.IApplyResult;
import com.bytedance.android.livesdk.chatroom.model.IAudienceLeaveInfoResponse;
import com.bytedance.android.livesdk.chatroom.model.IAudienceRecommendRoomResponse;
import com.bytedance.android.livesdk.chatroom.model.ILeaveChannelResponse;
import com.bytedance.android.livesdk.chatroom.model.LinkFinishResult;
import com.bytedance.android.livesdk.chatroom.model.interact.IAudienceLinkReplyResult;
import com.bytedance.android.livesdk.chatroom.model.interact.PermitResponse;
import com.bytedance.android.livesdk.link.model.bridge.IJoinChannelResultBridge;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Single;
import java.util.Map;

/* loaded from: classes52.dex */
public interface LinkApi {
    @FormUrlEncoded
    @POST("/webcast/linkmic_audience/apply/")
    Single<C12M5<IApplyResult>> apply(@Field("room_id") long j, @Field("anchor_id") long j2, @Field("anchor_open_id") String str, @FieldMap Map<String, String> map);

    @FormUrlEncoded
    @POST("/webcast/linkmic_audience/audience_leave_info/")
    Single<C12M5<IAudienceLeaveInfoResponse>> audienceLeaveInfo(@Field("room_id") long j, @Field("linkmic_unique_id") String str, @Field("source") int i);

    @FormUrlEncoded
    @POST("/webcast/linkmic_audience/audience_recommend_room/")
    Single<C12M5<IAudienceRecommendRoomResponse>> audienceRecommendRoom(@Field("room_id") long j);

    @FormUrlEncoded
    @POST("/webcast/linkmic_audience/finish/")
    Single<C12M5<LinkFinishResult>> finish(@Field("room_id") long j, @Field("request_source") String str, @FieldMap Map<String, String> map);

    @FormUrlEncoded
    @POST("/webcast/linkmic_audience/join_channel/")
    Single<C12M5<IJoinChannelResultBridge>> joinChannel(@Field("room_id") long j, @FieldMap Map<String, String> map);

    @FormUrlEncoded
    @POST("/webcast/linkmic_audience/kick_out/")
    Single<AbstractC19783912Ly> kickOut(@Field("room_id") long j, @Field("to_user_id") long j2, @Field("to_user_open_id") String str, @Field("sec_to_user_id") String str2, @Field("request_source") String str3);

    @FormUrlEncoded
    @POST("/webcast/linkmic_audience/leave/")
    Single<C12M5<ILeaveChannelResponse>> leaveChannel(@Field("room_id") long j, @Field("request_source") String str);

    @FormUrlEncoded
    @POST("/webcast/linkmic_audience/notify_join_rtc/")
    Single<AbstractC19783912Ly> notifyJoinRtc(@Field("room_id") long j, @Field("token") String str);

    @FormUrlEncoded
    @POST("/webcast/linkmic_audience/permit/")
    Single<C12M5<PermitResponse>> permit(@Field("room_id") long j, @Field("to_user_id") long j2, @Field("to_user_open_id") String str, @Field("sec_to_user_id") String str2);

    @FormUrlEncoded
    @POST("/webcast/linkmic_audience/reply/")
    Single<C12M5<IAudienceLinkReplyResult>> reply(@Field("room_id") long j, @Field("sec_to_user_id") String str, @Field("to_user_id") String str2, @Field("to_open_id") String str3, @Field("reply_type") int i, @Field("link_type") int i2, @FieldMap Map<String, String> map);
}
