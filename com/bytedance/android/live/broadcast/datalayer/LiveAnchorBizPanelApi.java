package com.bytedance.android.live.broadcast.datalayer;

import X.C12M5;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes34.dex */
public interface LiveAnchorBizPanelApi {
    @GET("/webcast/anchor/room_panel/get_room_panel")
    Observable<C12M5<AnchorBizPanelData>> queryAnchorBiz(@Query("room_id") long j);

    @POST("/webcast/anchor/room_panel/submit_suggest")
    Observable<C12M5<SubmitSuggestResponseData>> submitSuggestInfo(@Query("suggest_type") long j);
}
