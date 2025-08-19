package com.bytedance.android.live.user.api;

import X.C1430760nE7;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserExtra;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.HeaderMap;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import io.reactivex.Single;
import java.util.Map;

/* loaded from: classes25.dex */
public interface UserApi {
    @GET("/webcast/user/")
    Single<C1430760nE7<User, UserExtra>> queryUser(@QueryMap Map<String, String> map);

    @GET("/webcast/user/")
    Single<C1430760nE7<IBaseUser, UserExtra>> queryUser(@QueryMap Map<String, String> map, @HeaderMap Map<String, String> map2);

    @GET("/webcast/user/")
    Single<C1430760nE7<IBaseUser, UserExtra>> queryUserFlex(@Query("target_uid") String str, @Query("packed_level") long j, @Query("sec_target_uid") String str2);

    @GET("/webcast/user/")
    Single<C1430760nE7<User, UserExtra>> queryUserFlex(@Query("target_uid") String str, @Query("packed_level") long j, @Query("sec_target_uid") String str2, @Header("x-tt-request-tag") String str3);

    @GET("/webcast/user/")
    Single<C1430760nE7<IBaseUser, UserExtra>> queryUserFlex(@QueryMap Map<String, String> map);
}
