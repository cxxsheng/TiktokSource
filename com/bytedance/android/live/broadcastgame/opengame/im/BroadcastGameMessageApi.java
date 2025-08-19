package com.bytedance.android.live.broadcastgame.opengame.im;

import X.InterfaceC2334201GIl;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import java.util.Map;

/* loaded from: classes2.dex */
public interface BroadcastGameMessageApi {
    @FormUrlEncoded
    @POST("/webcast/im/fetch/")
    Call<InterfaceC2334201GIl> fetchMessageShortConnection(@Field("room_id") long j, @Field("fetch_rule") int i, @FieldMap Map<String, String> map);
}
