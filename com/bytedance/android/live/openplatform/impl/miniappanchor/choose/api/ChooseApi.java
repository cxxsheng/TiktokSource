package com.bytedance.android.live.openplatform.impl.miniappanchor.choose.api;

import X.C12M5;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.model.MiniAppEntranceResponse;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.model.MiniAppSearchEntranceResponse;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;

/* loaded from: classes25.dex */
public interface ChooseApi {
    @GET("/webcast/microapp/interact_entrance/")
    Observable<C12M5<MiniAppEntranceResponse>> fetchMiniList(@Query(Scene.SCENE_SERVICE) long j, @Query("room_id") long j2, @Query("cache_hash") String str);

    @GET("/webcast/microapp/search_entrance/")
    Observable<C12M5<MiniAppSearchEntranceResponse>> searchMiniApp(@Query(Scene.SCENE_SERVICE) long j, @Query("room_id") Long l, @Query("key_word") String str);
}
