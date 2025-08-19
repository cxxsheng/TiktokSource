package com.bytedance.android.livesdk.chatroom.api;

import X.C941030aUE;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes.dex */
public interface AssetAuthorizeApi {
    @POST("/hotsoon/misc/authorize_assets")
    Observable<C941030aUE<Object>> agreeAuthorize(@Query("authorize") int i);

    @GET("/hotsoon/misc/assets_authorize_tips")
    Observable<C941030aUE<Object>> isShowAuthorizeTips();
}
