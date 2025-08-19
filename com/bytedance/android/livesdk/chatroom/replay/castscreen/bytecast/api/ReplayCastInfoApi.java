package com.bytedance.android.livesdk.chatroom.replay.castscreen.bytecast.api;

import X.C075S;
import X.C941030aUE;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;
import io.reactivex.Single;

/* loaded from: classes34.dex */
public interface ReplayCastInfoApi {
    @GET("/webcast/show/episode/screen/")
    Observable<C941030aUE<C075S>> getCastScreenInfo(@Query("episode_id") long j);

    @GET("/webcast/show/screencast/setting/")
    Single<C941030aUE<Object>> queryCastUIConfig(@Query("room_id") long j, @Query("season_id") String str, @Query("episode_id") long j2, @Query("episode_type") int i, @Query("episode_sub_type_enum") int i2);
}
