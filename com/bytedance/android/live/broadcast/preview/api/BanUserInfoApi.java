package com.bytedance.android.live.broadcast.preview.api;

import X.C941030aUE;
import com.bytedance.android.live.broadcast.model.BanUserInfoResult;
import com.bytedance.retrofit2.http.GET;
import io.reactivex.Observable;

/* loaded from: classes52.dex */
public interface BanUserInfoApi {
    @GET("/webcast/user/ban_detail/")
    Observable<C941030aUE<BanUserInfoResult>> getBanUserInfo();
}
