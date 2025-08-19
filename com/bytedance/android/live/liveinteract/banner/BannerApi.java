package com.bytedance.android.live.liveinteract.banner;

import X.C12M5;
import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes51.dex */
public interface BannerApi {
    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/get_dynamic_activity_links/")
    Observable<C12M5<KtvActivityLinkResponse>> getActivityLinks(@Query("room_id") long j, @Query("activity_ids") String str, @Query("source") String str2);
}
