package com.bytedance.android.livesdk.ktvimpl.base.api;

import X.C12M5;
import com.bytedance.android.live.liveinteract.plantform.model.NewPlayerInfoListData;
import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Single;

/* loaded from: classes51.dex */
public interface KtvLinkApis {
    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/list/v2/")
    Single<C12M5<NewPlayerInfoListData>> getLinkListV2(@Query("room_id") long j, @Query("anchor_id") long j2, @Query("anchor_open_id") String str, @Query("is_ochannel_room") boolean z);
}
