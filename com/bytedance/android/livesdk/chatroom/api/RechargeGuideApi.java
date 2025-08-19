package com.bytedance.android.livesdk.chatroom.api;

import X.C941030aUE;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Path;
import io.reactivex.Observable;

/* loaded from: classes.dex */
public interface RechargeGuideApi {
    @GET("/live/room/{room_id}/notify_first_charge/")
    Observable<C941030aUE<Object>> notifyAnchor(@Path("room_id") long j);
}
