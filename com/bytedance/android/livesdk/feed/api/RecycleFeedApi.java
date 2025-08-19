package com.bytedance.android.livesdk.feed.api;

import X.C1430760nE7;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes52.dex */
public interface RecycleFeedApi {
    @GET("/webcast/show/collect_unread/")
    Observable<C1430760nE7<Object, Extra>> recycleVSDrawerFeed(@Query("episode_id_list") String str);
}
