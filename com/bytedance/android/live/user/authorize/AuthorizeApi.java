package com.bytedance.android.live.user.authorize;

import X.C1449110nhi;
import X.C941030aUE;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes25.dex */
public interface AuthorizeApi {
    @GET("/webcast/authorization/list/")
    Observable<C941030aUE<C1449110nhi>> checkAuthorizationStatus(@Query("from") String str, @Query("room_id") long j);

    @FormUrlEncoded
    @POST("/webcast/authorization/close/")
    Observable<C941030aUE<Void>> reportAuthorizationTipDismissed(@Field("from") String str);
}
