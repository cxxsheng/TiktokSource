package com.bytedance.android.live.broadcast.api;

import X.C12M5;
import com.bytedance.android.live.broadcast.api.model.ToolbarPermissionAlertResponse;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes51.dex */
public interface ToolbarPermissionAlertApi {
    @GET("/webcast/room/toolbar_permission_alert/")
    Observable<C12M5<ToolbarPermissionAlertResponse>> toolbarPermissionCheck(@Query("component_type") Long l, @Query("click_source") String str);
}
