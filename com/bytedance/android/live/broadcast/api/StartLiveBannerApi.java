package com.bytedance.android.live.broadcast.api;

import X.C941030aUE;
import com.bytedance.android.livesdk.chatroom.model.BannerInRoomCollection;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes.dex */
public interface StartLiveBannerApi {
    @GET("/webcast/room/live_page_banner/")
    Observable<C941030aUE<BannerInRoomCollection.BannerInfo>> queryStartLiveBanner(@Query("live_page_type") String str, @Query("user_type") int i);
}
