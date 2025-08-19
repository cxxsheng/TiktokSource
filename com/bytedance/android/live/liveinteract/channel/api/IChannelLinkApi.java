package com.bytedance.android.live.liveinteract.channel.api;

import X.C0A8U;
import X.C0A8V;
import X.C2381861I5t;
import X.C941030aUE;
import com.bytedance.android.live.liveinteract.linksecurity.CheckAudienceLinkersResponse;
import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.android.livesdk.link.model.ICheckLinkersResult;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Single;

/* loaded from: classes49.dex */
public interface IChannelLinkApi {
    @FormUrlEncoded
    @PbRequest("linkmic_audience")
    @POST("/webcast/linkmic_channel/check_audience_linkers/")
    Single<C941030aUE<CheckAudienceLinkersResponse>> checkChannelAudienceLinkers(@Field("room_id") long j, @Field("link_type") int i, @Field("silence_status") int i2, @Field("audio_capture_type") int i3, @Field("audio_publish_status") int i4, @Field("room_channel_id") long j2);

    @FormUrlEncoded
    @POST("/webcast/linkmic_channel/check_linkers/")
    Single<C941030aUE<ICheckLinkersResult>> checkChannelLinkers(@Field("room_id") long j, @Field("linkmic_id_list") String str, @Field("request_source") String str2, @Field("room_channel_id") long j2);

    @FormUrlEncoded
    @POST("/webcast/room_channel/linkmic_apply/")
    Single<C941030aUE<Object>> linkMicApply(@Field("room_id") long j, @Field("channel_id") long j2);

    @FormUrlEncoded
    @POST("/webcast/room_channel/linkmic_apply_cancel/")
    Single<C941030aUE<Void>> linkMicApplyCancel(@Field("room_id") long j, @Field("channel_id") long j2);

    @FormUrlEncoded
    @POST("/webcast/room_channel/linkmic_apply_reply/")
    Single<C941030aUE<Void>> linkMicApplyReply(@Field("room_id") long j, @Field("channel_id") long j2, @Field("sec_user_id") String str, @Field("is_permit") boolean z);

    @FormUrlEncoded
    @POST("/webcast/room_channel/linkmic_exit_channel/")
    Single<C941030aUE<Void>> linkMicExitChannel(@Field("room_id") long j, @Field("channel_id") long j2);

    @FormUrlEncoded
    @POST("/webcast/room_channel/linkmic_invite/")
    Single<C941030aUE<Void>> linkMicInvite(@Field("room_id") long j, @Field("channel_id") long j2, @Field("sec_user_id") String str);

    @FormUrlEncoded
    @POST("/webcast/room_channel/linkmic_invite_cancel/")
    Single<C941030aUE<Void>> linkMicInviteCancel(@Field("room_id") long j, @Field("channel_id") long j2, @Field("sec_user_id") String str);

    @FormUrlEncoded
    @POST("/webcast/room_channel/linkmic_invite_reply/")
    Single<C941030aUE<Void>> linkMicInviteReply(@Field("room_id") long j, @Field("channel_id") long j2, @Field("is_permit") boolean z);

    @FormUrlEncoded
    @POST("/webcast/room_channel/linkmic_join_channel/")
    Single<C941030aUE<C2381861I5t>> linkMicJoinChannel(@Field("room_id") long j, @Field("channel_id") long j2);

    @FormUrlEncoded
    @POST("/webcast/room_channel/linkmic_kick_out/")
    Single<C941030aUE<Void>> linkMicKickOut(@Field("room_id") long j, @Field("channel_id") long j2, @Field("sec_user_id") String str);

    @FormUrlEncoded
    @POST("/webcast/linkmic_channel/silence/")
    Single<C941030aUE<C0A8U>> linkMicSilence(@Field("room_id") long j, @Field("room_channel_id") long j2, @Field("sec_room_channel_owner_id") String str, @Field("to_sec_user_id") String str2);

    @FormUrlEncoded
    @POST("/webcast/linkmic_channel/unsilence/")
    Single<C941030aUE<C0A8V>> linkMicUnSilence(@Field("room_id") long j, @Field("room_channel_id") long j2, @Field("sec_room_channel_owner_id") String str, @Field("to_sec_user_id") String str2);
}
