package com.bytedance.android.live.broadcast.bgbroadcast.game.link.network;

import X.C0AMM;
import X.C0ARH;
import X.C0ARV;
import X.C1430760nE7;
import X.C941030aUE;
import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;
import io.reactivex.Single;

/* loaded from: classes39.dex */
public interface LinkCrossRoomApi {
    @PbRequest("multi_link")
    @GET("/webcast/linkmic/get_settings/")
    Single<C941030aUE<C0ARH>> getAnchorLinkSetting(@Query("room_id") long j, @Query("sec_user_id") String str);

    @PbRequest("multi_link")
    @GET("/webcast/linkmic/rivals/")
    Observable<C1430760nE7<C0ARV, C0AMM>> rivalsList(@Query("rivals_type") int i, @Query("use_last_recommend_result") boolean z);
}
