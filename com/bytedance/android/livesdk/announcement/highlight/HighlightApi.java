package com.bytedance.android.livesdk.announcement.highlight;

import X.C1430760nE7;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes51.dex */
public interface HighlightApi {
    @POST("/webcast/interaction/highlight_container/position/")
    Observable<C1430760nE7<Object, Extra>> updateHighlightContainerPosition(@Query("room_id") long j, @Query("x") double d, @Query("y") double d2, @Query("sync_version") long j2, @Query("item_id") long j3);
}
