package com.bytedance.android.live.broadcast.api;

import X.C403670FlS;
import X.C941030aUE;
import com.bytedance.android.live.broadcast.model.WaitingReviewInfo;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;

/* loaded from: classes51.dex */
public interface PixApi {
    @GET("/webcast/linkmic/get_blind_box/")
    Observable<C941030aUE<C403670FlS>> getBlindBox();

    @GET("/webcast/linkmic/unlock_blind_box/")
    Observable<C941030aUE<WaitingReviewInfo>> unlockBlindBox(@Query("resource_id") String str, @Query(MiPushMessage.KEY_EXTRA) String str2);
}
