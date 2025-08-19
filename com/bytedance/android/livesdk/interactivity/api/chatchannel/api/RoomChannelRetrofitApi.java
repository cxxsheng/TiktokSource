package com.bytedance.android.livesdk.interactivity.api.chatchannel.api;

import X.C1578880r51;
import X.C1578890r52;
import X.C1579400r5r;
import X.C1579540r65;
import X.C1579830r6Y;
import X.C1580000r6p;
import X.C1580010r6q;
import X.C1580020r6r;
import X.C1580030r6s;
import X.C1580070r6w;
import X.C1580090r6y;
import X.C941030aUE;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.model.ChannelChatResponse;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.Single;

/* loaded from: classes27.dex */
public interface RoomChannelRetrofitApi {
    @FormUrlEncoded
    @POST("/webcast/room_channel/access/")
    Observable<C941030aUE<C1579830r6Y>> accessChannel(@Field("room_id") long j, @Field("invite_id") long j2, @Field("channel_id") Long l, @Field("channel_create_type") Long l2, @Field("fans_channel_type") Long l3, @Field("group_id") Long l4);

    @FormUrlEncoded
    @POST("/webcast/room_channel/chat/")
    Observable<C941030aUE<ChannelChatResponse>> channelChat(@Field("room_id") long j, @Field("channel_id") long j2, @Field(MiPushMessage.KEY_CONTENT) String str, @Field("type") int i, @Field("emoji_id") long j3, @Field("interactive_emoji_display_name") String str2, @Field("rtf_content") String str3);

    @FormUrlEncoded
    @POST("/webcast/room_channel/create/")
    Observable<C941030aUE<C1579400r5r>> createChannel(@Field("room_id") long j, @Field("close_link_mic") boolean z);

    @FormUrlEncoded
    @POST("/webcast/room_channel/disband/")
    Observable<C941030aUE<C1578880r51>> disbandChannel(@Field("room_id") long j, @Field("channel_id") long j2);

    @FormUrlEncoded
    @POST("/webcast/room_channel/user_list/")
    Observable<C941030aUE<C1580090r6y>> getChannelUserList(@Field("room_id") long j, @Field("channel_id") long j2, @Field("offset") int i, @Field("limit") int i2);

    @GET("/webcast/linkmic_channel/get_rtc_info/")
    Single<C941030aUE<C1579540r65>> getRtcInfo(@Query("room_id") long j, @Query("link_type") int i, @Query("room_channel_id") long j2, @Query("room_channel_owner_id") String str);

    @FormUrlEncoded
    @POST("/webcast/room_channel/invite/")
    Observable<C941030aUE<C1580070r6w>> inviteChannel(@Field("room_id") long j, @Field("channel_id") long j2);

    @FormUrlEncoded
    @POST("/webcast/room_channel/invite_message/")
    Single<C941030aUE<C1580010r6q>> inviteMessage(@Field("room_id") long j, @Field("channel_id") long j2, @Field("invite_items") String str);

    @FormUrlEncoded
    @POST("/webcast/room_channel/kick_out/")
    Observable<C941030aUE<C1580030r6s>> kickOutChannel(@Field("room_id") long j, @Field("channel_id") long j2, @Field("user_id") String str, @Field("sec_uid") String str2);

    @FormUrlEncoded
    @POST("/webcast/room_channel/quit/")
    Observable<C941030aUE<C1578890r52>> quitChannel(@Field("room_id") long j, @Field("channel_id") long j2);

    @FormUrlEncoded
    @POST("/webcast/room_channel/access_reply/")
    Observable<C941030aUE<C1580000r6p>> replyAccessChannel(@Field("room_id") long j, @Field("channel_id") long j2, @Field("sec_user_id") String str, @Field("is_permit") boolean z);

    @FormUrlEncoded
    @POST("/webcast/room_channel/settings_set/")
    Observable<C941030aUE<C1580020r6r>> updateSetting(@Field("room_id") long j, @Field("channel_id") long j2, @Field("link_mic_switch") boolean z, @Field("member_invite_switch") boolean z2);
}
