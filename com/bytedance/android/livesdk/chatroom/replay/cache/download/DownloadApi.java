package com.bytedance.android.livesdk.chatroom.replay.cache.download;

import X.C941030aUE;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes34.dex */
public interface DownloadApi {
    @GET("/webcast/show/episode/info/?scene=renew_download_video")
    Observable<C941030aUE<Episode>> refreshVideo(@Query("episode_id") Long l);
}
