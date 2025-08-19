package com.bytedance.android.livesdk.chatroom.replay.toolbar.api;

import X.C12M5;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;
import kotlin.Unit;

/* loaded from: classes34.dex */
public interface ReplayDeleteApi {
    @GET("/webcast/show/replay/delete/")
    Observable<C12M5<Unit>> deleteReplay(@Query("episode_id") String str);
}
