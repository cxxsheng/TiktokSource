package com.bytedance.android.livesdk.feed.drawerfeed.api;

import X.C941030aUE;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes.dex */
public interface LiveHistoryApi {
    @GET("/webcast/distribution/delete_story/")
    Observable<C941030aUE<Object>> deleteStoryRequest(@Query("user_id") String str, @Query("anchor_ids") List<String> list);
}
