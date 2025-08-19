package com.bytedance.android.gamecp.business.gamebind.api;

import X.AbstractC19782212Lh;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes35.dex */
public interface GameRoleBindApi {
    @FormUrlEncoded
    @POST("/webcast/game/doulink/bind_role_auth/")
    Observable<AbstractC19782212Lh<Object>> bindRoleAuth(@Field("game_id") String str, @Field("auth_type") Integer num);
}
