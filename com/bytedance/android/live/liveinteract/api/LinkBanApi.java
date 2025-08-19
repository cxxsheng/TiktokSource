package com.bytedance.android.live.liveinteract.api;

import X.C12M5;
import com.bytedance.android.live.liveinteract.LatestBanRecord;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Single;

/* loaded from: classes25.dex */
public interface LinkBanApi {
    @GET("/webcast/review/get_latest_ban_record/")
    Single<C12M5<LatestBanRecord>> getLatestBanRecord(@Query("ban_type") long j);
}
