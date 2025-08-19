package com.bytedance.android.livesdk.commerce;

import X.C288390BBy;
import X.C941030aUE;
import X.C952950anS;
import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.Url;
import io.reactivex.Observable;

/* loaded from: classes52.dex */
public interface LiveCommerceApi {
    @GET
    Observable<C288390BBy<C952950anS, FeedExtra>> fetchLiveCommerce(@Url String str, @Query("user_id") long j, @Query("offset") long j2, @Query("count") long j3, @Query("from") String str2);

    @GET
    Observable<C941030aUE<Object>> fetchLiveGoodsUserStatus(@Url String str, @Query("user_id") long j);
}
