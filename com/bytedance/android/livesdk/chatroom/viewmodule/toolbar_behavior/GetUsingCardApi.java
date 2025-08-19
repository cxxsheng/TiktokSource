package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior;

import X.C037L;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes25.dex */
public interface GetUsingCardApi {
    @GET("https://aweme.snssdk.com/data/life/live/card/using/")
    Observable<C037L> checkUsingGroup(@Query("room_id") long j);
}
