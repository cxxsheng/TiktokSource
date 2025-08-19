package com.bytedance.android.live.liveinteract.plantform.api;

import X.C12M5;
import X.C259820A0b;
import X.C941030aUE;
import com.bytedance.android.live.base.UplinkService;
import com.bytedance.android.live.liveinteract.api.data.GalileoResponse;
import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.android.livesdk.chatroom.model.ISyncStreamResponseData;
import com.bytedance.android.livesdk.chatroom.model.SyncStreamInfoReqBean;
import com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;
import io.reactivex.Single;

/* loaded from: classes51.dex */
public interface LinkApis {
    @GET("/webcast/linkmic_audience/degrade_alert/")
    Observable<String> degradeAlertRequest(@Query("room_id") long j, @Query("degrade_alert_content") String str);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/galileo/")
    Observable<C12M5<GalileoResponse>> galileoParamsRequest();

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/init/v2/")
    Single<C12M5<ILinkInitResult>> initV2(@Query("room_id") long j, @Query("linkmic_vendor") int i, @Query("linkmic_layout") int i2, @Query("passive_start") boolean z, @Query(Scene.SCENE_SERVICE) int i3, @Query("supported_scenes") String str, @Query("source") int i4);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/init/v2/")
    Single<C12M5<ILinkInitResult>> initV2(@Query("room_id") long j, @Query("linkmic_vendor") int i, @Query("linkmic_layout") int i2, @Query("passive_start") boolean z, @Query(Scene.SCENE_SERVICE) int i3, @Query("supported_scenes") String str, @Query("source") int i4, @Query("ui_layout") int i5, @Query("init_type") int i6);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/init/v2/")
    Single<C12M5<ILinkInitResult>> initV2(@Query("room_id") long j, @Query("linkmic_vendor") int i, @Query("passive_start") boolean z, @Query(Scene.SCENE_SERVICE) int i2, @Query("supported_scenes") String str);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/init_rtc/")
    Single<C12M5<C259820A0b>> preInitRtc(@Query("room_id") long j);

    @UplinkService(10003)
    @POST("/webcast/im/send_sync_stream_info/")
    Observable<C941030aUE<ISyncStreamResponseData>> sendSyncStreamInfoRequest(@Body SyncStreamInfoReqBean syncStreamInfoReqBean);
}
