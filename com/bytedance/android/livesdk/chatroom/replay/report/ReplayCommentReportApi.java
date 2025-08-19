package com.bytedance.android.livesdk.chatroom.replay.report;

import X.C941030aUE;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Url;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import kotlin.Unit;

/* loaded from: classes34.dex */
public interface ReplayCommentReportApi {
    @FormUrlEncoded
    @POST
    Observable<C941030aUE<Unit>> reportVSChat(@Field("episode_id") long j, @Field("room_id") long j2, @Field("chat_type") int i, @Field("msg_id") long j3, @Field("sec_reported_user_id") String str, @Field("reported_user_open_id") String str2, @Field("reported_user_union_id") String str3, @Field(MiPushMessage.KEY_CONTENT) String str4, @Field("type") int i2, @Field("agree_msg_id") long j4, @Url String str5);
}
