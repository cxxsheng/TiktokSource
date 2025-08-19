package com.bytedance.android.live.livelink.api.guestlink.api;

import X.AbstractC19783912Ly;
import X.C12M5;
import X.C2520809nX;
import X.C2521009nZ;
import com.bytedance.android.livesdk.multilink.base.model.guestlink.IGuestLinkEnterChannelResponse;
import com.bytedance.android.livesdk.multilink.base.model.guestlink.IGuestLinkJoinLinkedChannelResponse;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Single;

/* loaded from: classes52.dex */
public interface GuestLinkApi {
    @FormUrlEncoded
    @POST("/webcast/linkmic_audience/guest_link_enter_channel/")
    Single<C12M5<IGuestLinkEnterChannelResponse>> enterChannel(@Field("room_id") long j, @Field("cur_channel_id") long j2, @Field("to_channel_id") long j3, @Field("enter_type") long j4);

    @FormUrlEncoded
    @POST("/webcast/linkmic_audience/guest_link_channel_finish/")
    Single<C12M5<C2520809nX>> finishChannel(@Field("room_id") long j, @Field("channel_id") long j2, @Field("request_source") String str);

    @FormUrlEncoded
    @POST("/webcast/linkmic_audience/guest_link_send_signal/")
    Single<AbstractC19783912Ly> guestLinkSendSignal(@Field("channel_id") long j, @Field("is_background") Long l, @Field("room_id") long j2);

    @FormUrlEncoded
    @POST("/webcast/linkmic_audience/guest_link_join_linked_channel/")
    Single<C12M5<IGuestLinkJoinLinkedChannelResponse>> joinChannel(@Field("room_id") long j, @Field("channel_id") long j2, @Field("link_type") long j3);

    @FormUrlEncoded
    @POST("/webcast/linkmic_audience/guest_link_leave_channel/")
    Single<C12M5<C2521009nZ>> leaveChannel(@Field("room_id") long j, @Field("channel_id") long j2, @Field("request_source") String str);
}
