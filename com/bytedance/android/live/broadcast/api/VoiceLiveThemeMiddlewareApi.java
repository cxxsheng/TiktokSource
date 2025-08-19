package com.bytedance.android.live.broadcast.api;

import X.C941030aUE;
import com.bytedance.android.livesdkapi.depend.model.live.audio.GetLatestBGResponse;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes8.dex */
public interface VoiceLiveThemeMiddlewareApi {
    @GET("/webcast/room/latest_bg/")
    Observable<C941030aUE<GetLatestBGResponse>> getLatestOfficeBg(@Query("bg_type") int i);
}
