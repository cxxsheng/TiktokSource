package com.bytedance.android.livesdk.chatroom.api;

import X.C288390BBy;
import X.C288400BBz;
import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes34.dex */
public interface EndPageRecommendRetrofitApi {
    @GET("/webcast/room/recommend_live/")
    Observable<C288390BBy<Room, FeedExtra>> getLive(@Query("room_id") long j);

    @GET("/webcast/room/recommend_item/")
    Observable<C288400BBz<Object>> getVideos(@Query("room_id") long j);
}
