package com.bytedance.android.live.broadcast.api;

import X.C941030aUE;
import com.bytedance.android.livesdkapi.depend.model.broadcast.BubbleDotListData;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes16.dex */
public interface BroadcastBubbleDotApi {
    @GET("/webcast/room/bubble_dot/list/")
    Observable<C941030aUE<BubbleDotListData>> getBubbleDotList(@Query("show_paths") String str, @Query("req_custom") String str2);
}
