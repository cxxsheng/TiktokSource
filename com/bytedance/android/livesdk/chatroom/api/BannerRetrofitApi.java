package com.bytedance.android.livesdk.chatroom.api;

import X.C941030aUE;
import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.android.livesdk.chatroom.model.BannerInRoomCollection;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes27.dex */
public interface BannerRetrofitApi {
    @GET("/webcast/room/live_end_page_banner/")
    Observable<C941030aUE<Object>> queryLiveEndPageBanner();

    @PbRequest("room")
    @GET("/webcast/room/in_room_banner/")
    Observable<C941030aUE<BannerInRoomCollection>> queryLiveRoomBanner(@Query("room_id") long j, @Query("user_type") int i, @Query("live_ad_type") int i2);

    @GET("/webcast/show/in_episode_banner/")
    Observable<C941030aUE<BannerInRoomCollection>> queryVSShowBanner(@Query("episode_id") long j);
}
