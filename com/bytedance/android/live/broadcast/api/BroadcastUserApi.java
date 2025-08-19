package com.bytedance.android.live.broadcast.api;

import X.C288400BBz;
import X.C302640Bmt;
import X.C941030aUE;
import X.C945150aas;
import com.bytedance.android.live.broadcast.api.model.PermissionResult;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.mime.TypedOutput;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.Map;

/* loaded from: classes16.dex */
public interface BroadcastUserApi {
    @GET("/webcast/user/permission/")
    Observable<C941030aUE<PermissionResult>> getUserPermission();

    @GET("/webcast/user/permission/")
    Observable<C941030aUE<PermissionResult>> getUserPermissionWithId(@Query("sec_anchor_id") String str, @Query("micro_app_entrance_visibility") String str2);

    @GET("/frisbee/task/get_task_list/")
    Observable<C288400BBz<C302640Bmt>> getUserTasks(@QueryMap Map<String, String> map);

    @POST("/webcast/room/upload/image/")
    Single<C941030aUE<C945150aas>> uploadAvatar(@Body TypedOutput typedOutput);
}
