package com.bytedance.android.livesdk.interactivity.api.publicscreen.api;

import X.C260300A1x;
import X.C941030aUE;
import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.model.MentionUserResponse;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import io.reactivex.Observable;

/* loaded from: classes27.dex */
public interface MentionChatApi {
    @FormUrlEncoded
    @PbRequest(UGCMonitor.EVENT_COMMENT)
    @POST("/webcast/interaction/get_chat_mention_msg/")
    Observable<C941030aUE<C260300A1x>> getHistoryMentionChat(@Field("room_id") long j);

    @FormUrlEncoded
    @POST("/webcast/interaction/get_chat_mention_list/")
    Observable<C941030aUE<MentionUserResponse>> getMentionUsers(@Field("room_id") long j, @Field("is_nickname_search") boolean z, @Field("nickname_keyword") String str);
}
