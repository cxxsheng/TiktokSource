package com.bytedance.android.livesdk.interactivity.publicscreen.panel.api;

import X.C1588070rJq;
import X.C941030aUE;
import com.bytedance.android.livesdk.interactivity.publicscreen.panel.model.ChatOptionResponse;
import com.bytedance.android.livesdk.interactivity.publicscreen.panel.model.GetChatOptionPanelStatusResponse;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes27.dex */
public interface ChatLikeApi {
    public static final C1588070rJq LIZ = C1588070rJq.LIZ;

    @FormUrlEncoded
    @POST("/webcast/room/chat_option/")
    Observable<C941030aUE<ChatOptionResponse>> ChatOption(@Field("room_id") long j, @Field("msg_id") long j2, @Field("option") int i);

    @FormUrlEncoded
    @POST("/webcast/room/chat_option_status/")
    Observable<GetChatOptionPanelStatusResponse> getChatMsgStatus(@Field("room_id") Long l, @Field("msg_id_list") String str);
}
