package com.bytedance.android.live.broadcast.preview.api;

import X.C12M5;
import X.C1449230nhu;
import X.C941030aUE;
import com.bytedance.android.live.broadcast.api.model.PermissionResult;
import com.bytedance.android.live.broadcast.api.model.PreCreateInfoResponse;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.model.RoomCreateBlockExtra;
import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;
import java.util.HashMap;

/* loaded from: classes25.dex */
public interface StartLiveApi {
    @GET("/webcast/room/continue/")
    Observable<C1449230nhu<Room>> continueRoom(@Query("resolution_key") String str);

    @GET("/webcast/room/continue/")
    Observable<C12M5<Room>> continueRoomWithPb(@Query("resolution_key") String str);

    @FormUrlEncoded
    @POST("/webcast/room/create/")
    Observable<C1449230nhu<Room>> createRoom(@FieldMap HashMap<String, String> map);

    @FormUrlEncoded
    @POST("/webcast/room/create/")
    Observable<ExtraResponse<Room, RoomCreateBlockExtra>> createRoomWithPb(@FieldMap HashMap<String, String> map);

    @GET("/webcast/room/pre_create_info/")
    Observable<C941030aUE<PreCreateInfoResponse>> getPrePreviewRoomCreateInfo(@Query("quick_live_source") String str, @Query("quick_live_biz_params") String str2);

    @GET("/webcast/room/pre_create_info/")
    Observable<C12M5<PreCreateInfoResponse>> getPrePreviewRoomCreateInfoPb(@Query("quick_live_source") String str, @Query("quick_live_biz_params") String str2);

    @PbRequest("room")
    @GET("/webcast/room/create_info/")
    Observable<C941030aUE<RoomCreateInfo>> getPreviewRoomCreateInfo(@Query("platform") int i, @Query("last_related_circle_id") long j, @Query("enable_preview_stream") boolean z, @Query("preview_resolutionkey") String str, @Query("quick_live_source") String str2, @Query("quick_live_biz_params") String str3);

    @GET("/webcast/user/permission/")
    Observable<C941030aUE<PermissionResult>> getUserPermissionWithId(@Query("sec_anchor_id") String str, @Query("micro_app_entrance_visibility") String str2);
}
