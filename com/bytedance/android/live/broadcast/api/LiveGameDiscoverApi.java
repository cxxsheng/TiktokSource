package com.bytedance.android.live.broadcast.api;

import X.C12M5;
import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes16.dex */
public interface LiveGameDiscoverApi {
    @GET("/webcast/game/recommend/feed/")
    Observable<ExtraResponse<List<FeedItem>, FeedExtra>> getLiveGameRecRoomList(@Query("count") Long l, @Query("offset") Long l2, @Query("enter_source") String str, @Query("aid") int i);

    @GET("/webcast/game/tab/")
    Observable<C12M5<LiveGameTab>> getLiveGameTab(@Query("enter_source") String str);

    @GET("/webcast/game/tab/feed/")
    Observable<ExtraResponse<List<FeedItem>, FeedExtra>> getLiveGameTabRoomList(@Query("id_str") String str, @Query("draw_room_id") String str2, @Query("is_draw") Long l, @Query("count") Long l2, @Query("offset") Long l3, @Query("enter_source") String str3, @Query("aid") int i);
}
