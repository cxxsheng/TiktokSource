package com.bytedance.android.live.openplatform.impl.miniappaudience.api;

import X.C12M5;
import X.C268910AZa;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;

/* loaded from: classes51.dex */
public interface AudiencePrivateMsgApi {
    @GET("/webcast/microapp/private_msg_tab/show/")
    Observable<C12M5<C268910AZa>> getPrivateMsgByToken(@Query(Constants.APP_ID) String str, @Query("token") String str2, @Query("room_id") long j);
}
