package com.bytedance.android.live.room.api.ssposter.api;

import X.C941030aUE;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.QueryMap;
import io.reactivex.Observable;
import java.util.HashMap;

/* loaded from: classes52.dex */
public interface LivePosterApi {
    @GET("/webcast/room/poster/")
    Observable<C941030aUE<PosterResponse>> queryLivePoster(@QueryMap HashMap<String, String> map);
}
