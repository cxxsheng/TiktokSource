package com.bytedance.android.livesdk.interactivity.comment.frequentchat.api;

import X.C1584410rDw;
import X.C2443709b6;
import X.C2581809xN;
import X.C941030aUE;
import com.bytedance.android.livesdk.interactivity.comment.frequentchat.model.FrequentChatListResponseData;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;

/* loaded from: classes27.dex */
public interface FrequentChatApi {
    public static final C1584410rDw LIZ = C1584410rDw.LIZ;

    @FormUrlEncoded
    @POST("/webcast/interaction/add_frequently_chat_content/")
    Observable<C941030aUE<C2443709b6>> addFrequentChat(@Field("room_id") long j, @Field(MiPushMessage.KEY_CONTENT) String str);

    @FormUrlEncoded
    @POST("/webcast/interaction/get_recommend_content/")
    Observable<C941030aUE<C2581809xN>> getRecommendChat(@Field("room_id") long j);

    @FormUrlEncoded
    @POST("/webcast/interaction/get_frequently_chat_content/")
    Observable<C941030aUE<FrequentChatListResponseData>> queryFrequentChatList(@Field("room_id") long j);

    @FormUrlEncoded
    @POST("/webcast/interaction/del_frequently_chat_content/")
    Observable<C941030aUE<Object>> removeFrequentChat(@Field("room_id") long j, @Field("content_id") long j2);

    @FormUrlEncoded
    @POST("/webcast/interaction/sort_frequently_chat_content/")
    Observable<C941030aUE<Object>> sortFrequentChatList(@Field("room_id") long j, @Field("sorted_id_list") String str);

    @FormUrlEncoded
    @POST("/webcast/interaction/update_frequently_chat_content/")
    Observable<C941030aUE<Object>> updateFrequentChat(@Field("room_id") long j, @Field("content_id") long j2, @Field("update_content") String str);
}
