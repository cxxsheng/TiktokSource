package com.bytedance.android.livesdk.interactivity.medialink.intercomment;

import X.C941030aUE;
import com.bytedance.android.livesdk.chatroom.interact.model.InterComData;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Single;

/* loaded from: classes39.dex */
public interface LinkInteractCommentApi {
    @GET("/webcast/interaction/intercom/close/")
    Single<C941030aUE<InterComData>> intercomClose(@Query("room_id") long j, @Query("channel_id") long j2);

    @GET("/webcast/interaction/intercom/invite/")
    Single<C941030aUE<InterComData>> intercomInvite(@Query("room_id") long j, @Query("channel_id") long j2);

    @GET("/webcast/interaction/intercom/reply/")
    Single<C941030aUE<InterComData>> intercomReply(@Query("room_id") long j, @Query("channel_id") long j2, @Query("reply_status") int i, @Query("always_reject") boolean z);
}
