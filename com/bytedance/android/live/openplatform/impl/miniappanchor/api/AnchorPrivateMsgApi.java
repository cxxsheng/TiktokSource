package com.bytedance.android.live.openplatform.impl.miniappanchor.api;

import X.C12M5;
import X.C1472910oK6;
import X.C2489509iU;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;

/* loaded from: classes25.dex */
public interface AnchorPrivateMsgApi {
    @GET("/webcast/microapp/private_msg_tab/get/")
    Observable<C12M5<C1472910oK6>> getPrivateMsgTab(@Query(Constants.APP_ID) String str, @Query("room_id") long j);

    @POST("/webcast/microapp/private_msg_tab/update/")
    Observable<C12M5<C2489509iU>> updatePrivateMsgTabStatus(@Query(Constants.APP_ID) String str, @Query("status") int i, @Query("room_id") long j);
}
