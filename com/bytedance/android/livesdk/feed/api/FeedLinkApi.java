package com.bytedance.android.livesdk.feed.api;

import X.C12M5;
import com.bytedance.android.live.liveinteract.plantform.model.NewPlayerInfoListData;
import com.bytedance.android.live.liveinteract.plantform.model.PlayerInfoListData;
import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Single;

/* loaded from: classes51.dex */
public interface FeedLinkApi {
    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/list/v2/")
    Single<C12M5<NewPlayerInfoListData>> getLinkListV2(@Query("room_id") long j, @Query("anchor_id") long j2, @Query("need_follow_info") boolean z);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/list/v2/")
    Single<C12M5<NewPlayerInfoListData>> getLinkListV2(@Query("room_id") long j, @Query("anchor_id") String str);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/list/")
    Single<C12M5<PlayerInfoListData>> getList(@Query("room_id") long j, @Query("anchor_id") String str, @Query("link_status") int i, @Query("link_type") int i2);
}
