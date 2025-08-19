package com.bytedance.android.live.broadcast.api;

import X.C1463680o5D;
import X.C941030aUE;
import com.bytedance.retrofit2.http.GET;
import io.reactivex.Observable;

/* loaded from: classes.dex */
public interface BroadcastConfigRetrofitApi {
    @GET("/webcast/room/live_scenario/")
    Observable<C941030aUE<C1463680o5D>> getBroadcastConfig();
}
