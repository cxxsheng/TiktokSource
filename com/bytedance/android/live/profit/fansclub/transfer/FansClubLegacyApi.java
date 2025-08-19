package com.bytedance.android.live.profit.fansclub.transfer;

import X.C17XG;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;

/* loaded from: classes2.dex */
public interface FansClubLegacyApi {
    @GET("https://lianmengapi.snssdk.com/ecom/fansclub/entrance/")
    Observable<C17XG> queryShopFansClubMe(@Query("author_id") String str, @Query("room_id") long j, @Query(Scene.SCENE_SERVICE) int i, @Query("join_source") int i2);
}
