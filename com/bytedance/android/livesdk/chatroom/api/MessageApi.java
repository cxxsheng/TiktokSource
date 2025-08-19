package com.bytedance.android.livesdk.chatroom.api;

import X.InterfaceC2334201GIl;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.Url;
import java.util.Map;

/* loaded from: classes2.dex */
public interface MessageApi {
    @FormUrlEncoded
    @POST("/webcast/im/fetch/")
    Call<InterfaceC2334201GIl> fetchMessagePbByteArraySource(@Field("room_id") long j, @Field("fetch_rule") int i, @FieldMap Map<String, String> map, @Query("keep_method") String str);

    @FormUrlEncoded
    @POST
    Call<InterfaceC2334201GIl> fetchMessagePbByteArraySource(@Url String str, @FieldMap Map<String, String> map, @Query("keep_method") String str2);
}
