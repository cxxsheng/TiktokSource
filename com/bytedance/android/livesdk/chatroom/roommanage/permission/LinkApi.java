package com.bytedance.android.livesdk.chatroom.roommanage.permission;

import X.AbstractC19783912Ly;
import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import io.reactivex.Single;
import java.util.Map;

/* loaded from: classes34.dex */
public interface LinkApi {
    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/update_settings/")
    Single<AbstractC19783912Ly> updateSetting(@Query("room_id") long j, @QueryMap Map<String, Object> map);
}
