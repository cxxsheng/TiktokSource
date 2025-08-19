package com.bytedance.android.livesdk.interactivity.api.chatchannel;

import X.C1576550r1G;
import X.C941030aUE;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.model.GetSecretChatMsgResponse;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.model.SecretChannelChatResponse;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;

/* loaded from: classes27.dex */
public interface SecretChatApi {
    public static final C1576550r1G LIZ = C1576550r1G.LIZ;

    @FormUrlEncoded
    @POST("/webcast/interaction/get_secret_chat_msg/")
    Observable<C941030aUE<GetSecretChatMsgResponse>> getHistorySecretChat(@Field("room_id") Long l, @Field("to_uid") Long l2);

    @FormUrlEncoded
    @POST("/webcast/room/secret_chat/")
    Observable<C941030aUE<SecretChannelChatResponse>> sendSecretChat(@Field("room_id") long j, @Field("to_uid") long j2, @Field(MiPushMessage.KEY_CONTENT) String str, @Field("type") long j3, @Field("reply_msg_id") Long l);
}
