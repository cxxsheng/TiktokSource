package com.bytedance.android.live.liveinteract.hamlet.api;

import X.C12M5;
import com.bytedance.android.live.liveinteract.hamlet.model.GetXplayInitInfoResponse;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Single;

/* loaded from: classes51.dex */
public interface HamletAvatarApi {
    @GET("/webcast/linkmic_audience/get_xplay_init_info/")
    Single<C12M5<GetXplayInitInfoResponse>> getXplayInitInfo(@Query("room_id") long j);
}
