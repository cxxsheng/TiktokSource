package com.bytedance.android.live.broadcastgame.api.stampavailable;

import X.C12M5;
import X.C263330ADo;
import com.bytedance.android.live.broadcastgame.api.model.InteractEntranceResponseV2;
import com.bytedance.android.live.broadcastgame.api.model.RoomInteractPanelData;
import com.bytedance.android.live.broadcastgame.api.model.SearchEntranceResponse;
import com.bytedance.android.live.broadcastgame.api.model.response.MiniAppEntrancePermissionResponse;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;

/* loaded from: classes25.dex */
public interface OpenPlatformApi {
    @GET("/webcast/room/interact_panel/")
    Observable<C12M5<RoomInteractPanelData>> fetchFeatureAllItemList(@Query("room_id") long j, @Query("effect_sdk_version") String str);

    @GET("/webcast/stamp/interact_entrance/")
    Observable<C12M5<InteractEntranceResponseV2>> fetchFeatureList(@Query(Scene.SCENE_SERVICE) long j, @Query("room_id") long j2, @Query("visibility_range") int i, @Query("effect_sdk_version") String str, @Query("live_scene") int i2, @Query("cache_hash") String str2);

    @GET("/webcast/stamp/interact_entrance/")
    Observable<C12M5<InteractEntranceResponseV2>> fetchFeatureListV3(@Query(Scene.SCENE_SERVICE) long j, @Query("room_id") long j2, @Query("visibility_range") int i, @Query("effect_sdk_version") String str, @Query("cache_hash") String str2, @Query("click_source") String str3, @Query("live_scene") int i2, @Query("version") long j3);

    @GET("/webcast/stamp/micro_app_entrance_permission")
    Observable<C12M5<MiniAppEntrancePermissionResponse>> requestEntrancePermission();

    @POST("/webcast/stamp/intro_panel_finished")
    Observable<C12M5<C263330ADo>> requestIntroPanelFinished();

    @GET("/webcast/stamp/search_entrance/")
    Observable<C12M5<SearchEntranceResponse>> searchEntrance(@Query(Scene.SCENE_SERVICE) long j, @Query("room_id") Long l, @Query("key_word") String str, @Query("live_scene") int i, @Query("effect_sdk_version") String str2);

    @GET("/webcast/stamp/search_entrance/")
    Observable<C12M5<SearchEntranceResponse>> searchEntranceV3(@Query(Scene.SCENE_SERVICE) long j, @Query("room_id") Long l, @Query("key_word") String str, @Query("effect_sdk_version") String str2, @Query("live_scene") int i, @Query("version") long j2);
}
