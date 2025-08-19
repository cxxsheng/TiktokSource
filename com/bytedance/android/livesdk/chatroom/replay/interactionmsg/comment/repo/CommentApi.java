package com.bytedance.android.livesdk.chatroom.replay.interactionmsg.comment.repo;

import X.C941030aUE;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.comment.dto.ShowChatResponse;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes34.dex */
public interface CommentApi {
    @FormUrlEncoded
    @POST("/webcast/show/chat/")
    Observable<C941030aUE<ShowChatResponse>> sendVSTextMessage(@FieldMap Map<String, String> map);
}
